package com.shutterwave.repository;

import com.shutterwave.model.Booking;
import com.shutterwave.dto.TimeRange;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // true if ANY booking intersects [start, end)
    @Query("""
        select case when count(b) > 0 then true else false end
        from Booking b
        where (b.status is null or lower(b.status) <> 'cancelled')
          and b.startDateTime < :end
          and b.endDateTime   > :start
    """)
    boolean existsOverlapping(@Param("start") LocalDateTime start,
                              @Param("end")   LocalDateTime end);

    // lightweight occupied ranges for a window (used by calendar / client check)
    // src/main/java/com/shutterwave/repository/BookingRepository.java

    @Query("""
    select new com.shutterwave.dto.TimeRange(b.startDateTime, b.endDateTime)
    from Booking b
    where (b.status is null or lower(b.status) <> 'cancelled')
      and b.endDateTime   >= :from
      and b.startDateTime <= :to
    order by b.startDateTime asc
""")
    List<TimeRange> findOccupiedBetween(@Param("from") LocalDateTime from,
                                        @Param("to")   LocalDateTime to);

}
