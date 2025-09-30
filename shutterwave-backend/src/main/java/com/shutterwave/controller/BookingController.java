package com.shutterwave.controller;

import com.shutterwave.model.Booking;
import com.shutterwave.service.BookingService;
import com.shutterwave.service.EmailService;
import com.shutterwave.validation.OnCreate;
import com.shutterwave.dto.TimeRange;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
public class BookingController {

    private final BookingService bookingService;
    private final EmailService emailService;

    public BookingController(BookingService bookingService, EmailService emailService) {
        this.bookingService = bookingService;
        this.emailService = emailService;
    }

    @GetMapping("/booking")
    public String showBookingForm(Model model) {
        model.addAttribute("booking", new Booking());
        model.addAttribute("upcoming", bookingService.upcoming(5));

        String minDateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
        model.addAttribute("minDateTime", minDateTime);
        return "booking";
    }

    @PostMapping("/booking")
    public String submitBooking(
            // 🔁 CHANGED: use group validation for create flow
            @Validated(OnCreate.class) @ModelAttribute("booking") Booking booking,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model) {

        // Base validation
        if (booking.getStartDateTime() != null && booking.getEndDateTime() != null) {
            if (!booking.getEndDateTime().isAfter(booking.getStartDateTime())) {
                bindingResult.addError(new ObjectError("booking", "End time must be after start time."));
            }
        }

        // Availability check
        if (!bindingResult.hasErrors()
                && !bookingService.isRangeAvailable(booking.getStartDateTime(), booking.getEndDateTime())) {
            bindingResult.addError(new ObjectError("booking",
                    "Selected time overlaps with an existing booking. Please choose another slot."));
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("upcoming", bookingService.upcoming(5));
            String minDateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
            model.addAttribute("minDateTime", minDateTime);
            return "booking";
        }

        // Save booking
        bookingService.save(booking);

        // ✅ Send confirmation email to client
        String subject = "Booking Confirmation – " + booking.getEventType();
        String body = "Hi " + booking.getClientName() + ",\n\n"
                + "Your booking has been confirmed.\n\n"
                + "Start: " + booking.getStartDateTime() + "\n"
                + "End: " + booking.getEndDateTime() + "\n"
                + "Location: " + booking.getLocation() + "\n"
                + "Status: " + booking.getStatus() + "\n\n"
                + "Thank you for choosing ShutterWave Creation!";

        emailService.sendBookingConfirmation(booking.getClientEmail(), subject, body);

        // (Optional) Notify admin of new booking
        emailService.notifyAdminNewBooking(booking);

        redirectAttributes.addFlashAttribute("successMessage", "Booking saved successfully! A confirmation email has been sent.");
        return "redirect:/booking";
    }

    @PostMapping("/booking/cancel/{id}")
    public String cancelBooking(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        bookingService.cancel(id);
        redirectAttributes.addFlashAttribute("successMessage", "Booking cancelled successfully.");
        return "redirect:/booking";
    }

    @PostMapping("/booking/reschedule/{id}")
    public String rescheduleBooking(@PathVariable Long id,
                                    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime newStart,
                                    @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime newEnd,
                                    RedirectAttributes redirectAttributes) {

        if (!bookingService.isRangeAvailable(newStart, newEnd)) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Cannot reschedule: new time overlaps with an existing booking.");
            return "redirect:/booking";
        }
        bookingService.reschedule(id, newStart, newEnd);
        redirectAttributes.addFlashAttribute("successMessage", "Booking rescheduled successfully.");
        return "redirect:/booking";
    }

    /* ===== JSON endpoint used by the client to pre-check availability ===== */
    @GetMapping("/api/bookings/occupied")
    @ResponseBody
    public List<TimeRange> occupied(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        LocalDateTime start = from.atStartOfDay();
        LocalDateTime end   = to.atTime(LocalTime.MAX);
        return bookingService.occupiedBetween(start, end);
    }
}
