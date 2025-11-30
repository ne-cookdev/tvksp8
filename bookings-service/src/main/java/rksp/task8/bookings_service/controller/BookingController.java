package rksp.task8.bookings_service.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import rksp.task8.bookings_service.dto.BookingResponse;
import rksp.task8.bookings_service.dto.CreateBookingRequest;
import rksp.task8.bookings_service.service.BookingService;

import java.util.List;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @PostMapping("/room")
    public BookingResponse createBookingBooking(@Valid @RequestBody CreateBookingRequest request) {
        return bookingService.createRoomBooking(request);
    }

    @PostMapping("/car")
    public BookingResponse createCarBooking(@Valid @RequestBody CreateBookingRequest request) {
        return bookingService.createCarBooking(request);
    }


    @GetMapping()
    public List<BookingResponse> getAllBookings() {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public BookingResponse getBooking(@PathVariable Long id) {
        return bookingService.getBooking(id);
    }
}
