package rksp.task8.bookings_service.dto;

import rksp.task8.bookings_service.entity.BookingStatus;
import rksp.task8.bookings_service.entity.BookingType;

import java.time.LocalDateTime;

public record BookingResponse(
        Long id,
        Long propertyId,
        String contact,
        LocalDateTime startAt,
        LocalDateTime endAt,
        BookingStatus status,
        BookingType type
) {}