package rksp.task8.rooms_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rksp.task8.rooms_service.entity.Room;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    List<Room> findAllByActive(Boolean active);
}