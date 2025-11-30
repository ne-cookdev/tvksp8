package rksp.task8.cars_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import rksp.task8.cars_service.dto.CarResponse;
import rksp.task8.cars_service.service.CarService;

import java.util.List;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class CarController {
    private final CarService carService;

    @GetMapping
    public List<CarResponse> getAllCars(){
        return carService.getAllCars();
    }

    @GetMapping("/active")
    public List<CarResponse> getAllActiveCars(){
        return carService.getAllActiveCars();
    }

    @PatchMapping("/{id}/status")
    public CarResponse updateStatusById(
            @PathVariable Long id,
            @RequestParam boolean active
    ) {
        return carService.updateStatusById(id, active);
    }

    @GetMapping("/{id}")
    public CarResponse getCarById(@PathVariable Long id){
        return carService.getCarById(id);
    }
}
