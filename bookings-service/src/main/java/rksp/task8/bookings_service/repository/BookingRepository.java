package rksp.task8.bookings_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rksp.task8.bookings_service.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
