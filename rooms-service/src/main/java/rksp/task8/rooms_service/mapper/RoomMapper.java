package rksp.task8.rooms_service.mapper;

import rksp.task8.rooms_service.dto.RoomResponse;
import rksp.task8.rooms_service.entity.Room;

public class RoomMapper {
    public static RoomResponse toDto(Room room) {
        return new RoomResponse(
                room.getId(),
                room.getName(),
                room.getPrice(),
                room.getType(),
                room.getActive()
        );
    }
}