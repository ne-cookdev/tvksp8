package rksp.task8.bookings_service.service;

import rksp.task8.bookings_service.dto.BookingResponse;
import rksp.task8.bookings_service.dto.CreateBookingRequest;

import java.util.List;

public interface BookingService {
    BookingResponse createRoomBooking(CreateBookingRequest request);

    BookingResponse createCarBooking(CreateBookingRequest request);

    BookingResponse getBooking(Long id);

    List<BookingResponse> getAllBookings();
}
