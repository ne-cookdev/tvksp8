package rksp.task8.bookings_service.annotations;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import rksp.task8.bookings_service.validators.BookingDatesValidator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = BookingDatesValidator.class)
public @interface ValidBookingDates {
    String message() default "startAt must be earlier than endAt";

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}