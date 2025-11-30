package rksp.task8.cars_service.mapper;

import rksp.task8.cars_service.dto.CarResponse;
import rksp.task8.cars_service.entity.Car;

public class CarMapper {
    public static CarResponse toDto(Car car) {
        return new CarResponse(
                car.getId(),
                car.getName(),
                car.getPrice(),
                car.getType(),
                car.getActive()
        );
    }
}
