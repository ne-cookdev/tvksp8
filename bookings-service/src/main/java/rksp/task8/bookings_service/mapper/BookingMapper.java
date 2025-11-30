package rksp.task8.bookings_service.mapper;

import rksp.task8.bookings_service.dto.BookingResponse;
import rksp.task8.bookings_service.entity.Booking;

public class BookingMapper {
    public static BookingResponse toDto(Booking b) {
        return new BookingResponse(
                b.getId(),
                b.getPropertyId(),
                b.getContact(),
                b.getStartAt(),
                b.getEndAt(),
                b.getStatus(),
                b.getType()
        );
    }
}