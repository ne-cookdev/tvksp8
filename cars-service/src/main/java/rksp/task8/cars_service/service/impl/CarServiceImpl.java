package rksp.task8.cars_service.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import rksp.task8.cars_service.dto.CarResponse;
import rksp.task8.cars_service.entity.Car;
import rksp.task8.cars_service.mapper.CarMapper;
import rksp.task8.cars_service.repository.CarRepository;
import rksp.task8.cars_service.service.CarService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {
    private final CarRepository carRepository;

    @Override
    public CarResponse getCarById(Long id){
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Car not found"));
        return CarMapper.toDto(car);
    }

    @Override
    public CarResponse updateStatusById(Long id, boolean active) {
        Car car = carRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Car not found"));

        car.setActive(active);
        return CarMapper.toDto(carRepository.save(car));
    }

    @Override
    public List<CarResponse> getAllActiveCars(){
        return carRepository.findAllByActive(true)
                .stream()
                .map(CarMapper::toDto)
                .toList();
    }

    @Override
    public List<CarResponse> getAllCars(){
        return carRepository.findAll()
                .stream()
                .map(CarMapper::toDto)
                .toList();
    }
}
