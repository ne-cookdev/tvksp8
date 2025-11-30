package rksp.task8.rooms_service.dto;

public record RoomResponse(
        Long id,
        String name,
        Integer price,
        String type,
        Boolean active
) {}
