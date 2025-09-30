package com.shutterwave.controller;

import com.shutterwave.model.Booking;
import com.shutterwave.service.BookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class HomeController {

    private final BookingService bookingService;

    public HomeController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping({"/", })
    public String home(Model model) {

        // All bookings (reuse existing service)
        List<Booking> all = bookingService.listAll();

        // Upcoming (next 10) via your existing method
        List<Booking> upcoming = bookingService.upcoming(10);

        // Today's bookings (filter in-memory so we don't add repo code)
        LocalDate today = LocalDate.now();
        LocalDateTime start = today.atStartOfDay();
        LocalDateTime end   = today.plusDays(1).atStartOfDay();

        List<Booking> todayList = all.stream()
                .filter(b -> b.getStartDateTime() != null)
                .filter(b -> !b.getStartDateTime().isBefore(start) && b.getStartDateTime().isBefore(end))
                .sorted(Comparator.comparing(Booking::getStartDateTime))
                .collect(Collectors.toList());

        // Recent bookings (latest 5 by createdAt if present; otherwise by id)
        List<Booking> recent = all.stream()
                .sorted((a,b) -> {
                    if (a.getCreatedAt() != null && b.getCreatedAt() != null) {
                        return b.getCreatedAt().compareTo(a.getCreatedAt());
                    }
                    // fallback: higher id first
                    return Long.compare(b.getId() == null ? 0 : b.getId(), a.getId() == null ? 0 : a.getId());
                })
                .limit(5)
                .collect(Collectors.toList());

        // Simple stats for the cards on home.html
        model.addAttribute("totalCount", all.size());
        model.addAttribute("upcomingCount", upcoming.size());
        model.addAttribute("todayCount", todayList.size());

        // Lists shown on the page
        model.addAttribute("upcoming", upcoming);
        model.addAttribute("today", todayList);
        model.addAttribute("recent", recent);

        // Page title etc.
        model.addAttribute("siteTitle", "ShutterWave Creation");

        return "home";  // renders templates/home.html
    }

    // Optional convenience routes (only if you have the views)
    @GetMapping("/calendar")
    public String calendar() { return "admin_calender"; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/admin")
    public String admin() {
        // You can return an existing admin page if you have one
        // return "admin_calender";
        return "admin_dashboard"; // templates/admin_dashboard.html (stub below)
    }
}

