package com.shutterwave.service;

import com.shutterwave.model.Booking;
import com.shutterwave.dto.TimeRange;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface BookingService {
    Booking save(Booking booking);
    boolean isTimeSlotAvailable(Booking booking);
    List<Booking> upcoming(int limit);
    List<Booking> listAll();
    Page<Booking> listAll(Pageable pageable);
    Optional<Booking> findById(Long id);
    boolean isRangeAvailable(LocalDateTime start, LocalDateTime end);
    List<TimeRange> occupiedBetween(LocalDateTime from, LocalDateTime to);

    // optional (you added these earlier)
    void cancel(Long id);
    void reschedule(Long id, LocalDateTime newStart, LocalDateTime newEnd);
}
