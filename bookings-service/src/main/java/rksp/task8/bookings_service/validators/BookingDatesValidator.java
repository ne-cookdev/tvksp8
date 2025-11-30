package rksp.task8.bookings_service.validators;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import rksp.task8.bookings_service.annotations.ValidBookingDates;
import rksp.task8.bookings_service.dto.CreateBookingRequest;

public class BookingDatesValidator implements ConstraintValidator<ValidBookingDates, CreateBookingRequest> {

    @Override
    public boolean isValid(CreateBookingRequest request, ConstraintValidatorContext context) {

        if (request == null) return true;

        if (request.startAt() == null || request.endAt() == null) {
            return false;
        }

        return request.startAt().isBefore(request.endAt());
    }
}