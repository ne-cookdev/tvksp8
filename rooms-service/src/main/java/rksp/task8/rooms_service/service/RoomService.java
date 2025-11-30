package rksp.task8.rooms_service.service;

import rksp.task8.rooms_service.dto.RoomResponse;

import java.util.List;

public interface RoomService {
    RoomResponse getRoomById(Long id);

    RoomResponse updateStatusById(Long id, boolean active);

    List<RoomResponse> getAllActiveRooms();

    List<RoomResponse> getAllRooms();
}
