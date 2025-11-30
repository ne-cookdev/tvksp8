package rksp.task8.bookings_service.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import rksp.task8.bookings_service.annotations.ValidBookingDates;

import java.time.LocalDateTime;


@ValidBookingDates
public record CreateBookingRequest(
        @NotNull
        Long propertyId,

        @NotNull
        String contact,

        @NotNull
        @FutureOrPresent(message = "startAt must be in the present or future")
        LocalDateTime startAt,

        @NotNull
        LocalDateTime endAt
) {}
