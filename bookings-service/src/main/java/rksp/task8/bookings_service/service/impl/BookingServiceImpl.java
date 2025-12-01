package rksp.task8.bookings_service.service.impl;

import feign.FeignException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import rksp.task8.bookings_service.client.CarClient;
import rksp.task8.bookings_service.client.RoomsClient;
import rksp.task8.bookings_service.dto.*;
import rksp.task8.bookings_service.entity.Booking;
import rksp.task8.bookings_service.entity.BookingStatus;
import rksp.task8.bookings_service.entity.BookingType;
import rksp.task8.bookings_service.mapper.BookingMapper;
import rksp.task8.bookings_service.messaging.BookingEventProducer;
import rksp.task8.bookings_service.repository.BookingRepository;
import rksp.task8.bookings_service.service.BookingService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {
    private final BookingRepository bookingRepository;
    private final BookingEventProducer producer;
    private final RoomsClient roomsClient;
    private final CarClient carClient;

    @Override
    @Transactional
    public BookingResponse createRoomBooking(CreateBookingRequest request) {
        try {
            RoomResponse room = roomsClient.getRoomById(request.propertyId());
            if (room == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found");
            } else if (!room.active()){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Room already occupied");
            }
        } catch (FeignException.NotFound exc) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found");
        }


        try {
            roomsClient.updateRoomStatusById(request.propertyId(), false);
        } catch (Exception exc) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Unable to reserve room now");
        }

        try {
            Booking booking = Booking.builder()
                    .propertyId(request.propertyId())
                    .contact(request.contact())
                    .startAt(request.startAt())
                    .endAt(request.endAt())
                    .status(BookingStatus.ACTIVE)
                    .type(BookingType.ROOM)
                    .build();

            producer.publishBookingCreated(String.valueOf(request.contact()));

            return BookingMapper.toDto(bookingRepository.save(booking));
        } catch (Exception exc) {
            roomsClient.updateRoomStatusById(request.propertyId(), true);
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Unable to save booking now");
        }
    }

    @Override
    public BookingResponse createCarBooking(CreateBookingRequest request) {
        try {
            CarResponse car = carClient.getCarById(request.propertyId());
            if (car == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Car not found");
            } else if (!car.active()){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Car already occupied");
            }
        } catch (FeignException.NotFound exc) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Car not found");
        }


        try {
            carClient.updateCarStatusById(request.propertyId(), false);
        } catch (Exception exc) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Unable to reserve car now");
        }

        try {
            Booking booking = Booking.builder()
                    .propertyId(request.propertyId())
                    .contact(request.contact())
                    .startAt(request.startAt())
                    .endAt(request.endAt())
                    .status(BookingStatus.ACTIVE)
                    .type(BookingType.CAR)
                    .build();

            return BookingMapper.toDto(bookingRepository.save(booking));
        } catch (Exception exc) {
            carClient.updateCarStatusById(request.propertyId(), true);
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "Unable to save booking now");
        }
    }

    @Override
    public BookingResponse getBooking(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));
        return BookingMapper.toDto(booking);
    }

    @Override
    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(BookingMapper::toDto)
                .toList();
    }
}
