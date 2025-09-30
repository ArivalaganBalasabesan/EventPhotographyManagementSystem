package com.shutterwave.service.impl;

import com.shutterwave.repository.BookingRepository;
import com.shutterwave.model.Booking;
import com.shutterwave.service.BookingService;
import com.shutterwave.dto.TimeRange;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class BookingServiceImpl implements BookingService {

    private final BookingRepository repo;

    public BookingServiceImpl(BookingRepository repo) {
        this.repo = repo;
    }

    // ===== Admin list (paged) =====
    @Override
    @Transactional(readOnly = true)
    public Page<Booking> listAll(Pageable pageable) {
        return repo.findAll(pageable);
    }

    // ===== CRUD & helpers =====
    @Override
    public Booking save(Booking booking) {
        return repo.save(booking);
    }

    // Added for AdminController (details / reschedule pages)
    @Override
    @Transactional(readOnly = true)
    public Optional<Booking> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isTimeSlotAvailable(Booking booking) {
        return isRangeAvailable(booking.getStartDateTime(), booking.getEndDateTime());
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isRangeAvailable(LocalDateTime start, LocalDateTime end) {
        if (start == null || end == null || !end.isAfter(start)) return false;
        return !repo.existsOverlapping(start, end);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimeRange> occupiedBetween(LocalDateTime from, LocalDateTime to) {
        return repo.findOccupiedBetween(from, to);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Booking> upcoming(int limit) {
        List<Booking> all = repo.findAll();
        return all.stream()
                .filter(b -> b.getStartDateTime() != null && b.getStartDateTime().isAfter(LocalDateTime.now()))
                .sorted(Comparator.comparing(Booking::getStartDateTime))
                .limit(limit)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Booking> listAll() {
        return repo.findAll();
    }

    @Override
    public void cancel(Long id) {
        repo.findById(id).ifPresent(b -> {
            b.setStatus("Cancelled");
            repo.save(b);
        });
    }

    @Override
    public void reschedule(Long id, LocalDateTime newStart, LocalDateTime newEnd) {
        repo.findById(id).ifPresent(b -> {
            b.setStartDateTime(newStart);
            b.setEndDateTime(newEnd);
            repo.save(b);
        });
    }
}
