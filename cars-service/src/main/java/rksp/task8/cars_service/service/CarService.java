package rksp.task8.cars_service.service;

import rksp.task8.cars_service.dto.CarResponse;

import java.util.List;

public interface CarService {
    CarResponse getCarById(Long id);

    CarResponse updateStatusById(Long id, boolean active);

    List<CarResponse> getAllActiveCars();

    List<CarResponse> getAllCars();
}
