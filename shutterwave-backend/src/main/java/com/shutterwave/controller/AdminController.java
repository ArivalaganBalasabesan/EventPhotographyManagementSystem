package com.shutterwave.controller;

import com.shutterwave.model.Booking;
import com.shutterwave.service.BookingService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

@Controller
public class AdminController {

    private final BookingService bookingService;

    public AdminController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping("/admin/bookings")
    public String bookings(@RequestParam(defaultValue = "0") int page,
                           @RequestParam(defaultValue = "10") int size,
                           @RequestParam(defaultValue = "startDateTime") String sort,
                           @RequestParam(defaultValue = "desc") String dir,
                           Model model) {

        Sort.Direction direction = "asc".equalsIgnoreCase(dir) ? Sort.Direction.ASC : Sort.Direction.DESC;
        Pageable pageable = PageRequest.of(page, size, Sort.by(direction, sort));

        Page<Booking> bookings = bookingService.listAll(pageable);

        model.addAttribute("bookings", bookings);
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        model.addAttribute("reverseDir", "asc".equalsIgnoreCase(dir) ? "desc" : "asc");

        // IMPORTANT: return logical view name (no .html)
        return "admin_bookings";
    }

    @PostMapping("/admin/bookings/cancel/{id}")
    public String cancelFromAdmin(@PathVariable Long id,
                                  @RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "10") int size,
                                  @RequestParam(defaultValue = "createdAt") String sort,
                                  @RequestParam(defaultValue = "desc") String dir,
                                  RedirectAttributes ra) {
        bookingService.cancel(id);
        ra.addFlashAttribute("successMessage", "Booking cancelled.");
        return "redirect:/admin/bookings?page=" + page + "&size=" + size + "&sort=" + sort + "&dir=" + dir;
    }

    @GetMapping("/admin/bookings/{id}/reschedule")
    public String showReschedule(@PathVariable Long id, Model model,
                                 @RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "10") int size,
                                 @RequestParam(defaultValue = "createdAt") String sort,
                                 @RequestParam(defaultValue = "desc") String dir) {
        Booking b = bookingService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid booking id: " + id));
        model.addAttribute("booking", b);
        model.addAttribute("page", page);
        model.addAttribute("size", size);
        model.addAttribute("sort", sort);
        model.addAttribute("dir", dir);
        return "admin_reschedule";
    }

    @PostMapping("/admin/bookings/{id}/reschedule")
    public String doReschedule(@PathVariable Long id,
                               @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime newStart,
                               @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime newEnd,
                               @RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "10") int size,
                               @RequestParam(defaultValue = "createdAt") String sort,
                               @RequestParam(defaultValue = "desc") String dir,
                               RedirectAttributes ra) {

        if (!bookingService.isRangeAvailable(newStart, newEnd)) {
            ra.addFlashAttribute("errorMessage", "Overlap with another booking.");
            return "redirect:/admin/bookings?page=" + page + "&size=" + size + "&sort=" + sort + "&dir=" + dir;
        }
        bookingService.reschedule(id, newStart, newEnd);
        ra.addFlashAttribute("successMessage", "Booking rescheduled.");
        return "redirect:/admin/bookings?page=" + page + "&size=" + size + "&sort=" + sort + "&dir=" + dir;
    }
}
