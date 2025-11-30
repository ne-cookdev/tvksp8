package rksp.task8.cars_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rksp.task8.cars_service.entity.Car;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findAllByActive(Boolean active);
}
