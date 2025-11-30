package rksp.task8.rooms_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import rksp.task8.rooms_service.dto.RoomResponse;
import rksp.task8.rooms_service.service.RoomService;

import java.util.List;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @GetMapping
    public List<RoomResponse> getAllRooms() {
        return roomService.getAllRooms();
    }

    @GetMapping("/active")
    public List<RoomResponse> getActiveRooms() {
        return roomService.getAllActiveRooms();
    }

    @PatchMapping("/{id}/status")
    public RoomResponse updateStatusById(
            @PathVariable Long id,
            @RequestParam boolean active
    ) {
        return roomService.updateStatusById(id, active);
    }

    @GetMapping("/{id}")
    public RoomResponse getRoomById(@PathVariable Long id) {
        return roomService.getRoomById(id);
    }
}
