package rksp.task8.cars_service.dto;

public record CarResponse (
    Long id,
    String name,
    Integer price,
    String type,
    Boolean active
) {}
