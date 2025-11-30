package rksp.task8.bookings_service.dto;

public record RoomResponse(
        Long id,
        String name,
        Integer price,
        String type,
        Boolean active
) {}
