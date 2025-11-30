package rksp.task8.bookings_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import rksp.task8.bookings_service.config.FeignConfig;
import rksp.task8.bookings_service.dto.RoomResponse;

@FeignClient(
        name = "rooms-service",
        url = "${clients.rooms-service.url}",
        configuration = FeignConfig.class
)
public interface RoomsClient {
    @GetMapping("/{id}")
    RoomResponse getRoomById(@PathVariable Long id);

    @PatchMapping("/{id}/status")
    RoomResponse updateRoomStatusById(
            @PathVariable Long id,
            @RequestParam boolean active
    );
}