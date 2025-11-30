package rksp.task8.rooms_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import rksp.task8.rooms_service.dto.RoomResponse;
import rksp.task8.rooms_service.entity.Room;
import rksp.task8.rooms_service.mapper.RoomMapper;
import rksp.task8.rooms_service.repository.RoomRepository;
import rksp.task8.rooms_service.service.RoomService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {
    private final RoomRepository roomRepository;

    @Override
    public RoomResponse getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found"));
        return RoomMapper.toDto(room);
    }

    @Override
    public RoomResponse updateStatusById(Long id, boolean active){
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Room not found"));

        room.setActive(active);
        return RoomMapper.toDto(roomRepository.save(room));
    }

    @Override
    public List<RoomResponse> getAllActiveRooms() {
        return roomRepository.findAllByActive(true)
                .stream()
                .map(RoomMapper::toDto)
                .toList();
    }

    @Override
    public List<RoomResponse> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(RoomMapper::toDto)
                .toList();
    }
}
