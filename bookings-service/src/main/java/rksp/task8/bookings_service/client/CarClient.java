package rksp.task8.bookings_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import rksp.task8.bookings_service.config.FeignConfig;
import rksp.task8.bookings_service.dto.CarResponse;

@FeignClient(
        name = "cars-service",
        url = "${clients.cars-service.url}",
        configuration = FeignConfig.class
)
public interface CarClient {
    @GetMapping("/{id}")
    CarResponse getCarById(@PathVariable Long id);

    @PatchMapping("/{id}/status")
    CarResponse updateCarStatusById(
            @PathVariable Long id,
            @RequestParam boolean active
    );
}
