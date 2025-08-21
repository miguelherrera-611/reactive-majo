package com.automotive.vehicleapi.repository;

import com.automotive.vehicleapi.model.Vehicle;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface VehicleRepository extends ReactiveCrudRepository<Vehicle, Long> {

    // Buscar vehículos por marca
    Flux<Vehicle> findByBrandIgnoreCase(String brand);

    // Buscar vehículos por modelo
    Flux<Vehicle> findByModelIgnoreCase(String model);

    // Buscar vehículos por año
    Flux<Vehicle> findByYear(Integer year);

    // Buscar vehículos por estado
    Flux<Vehicle> findByStatus(Vehicle.VehicleStatus status);

    // Buscar vehículos por rango de precio
    Flux<Vehicle> findByPriceBetween(java.math.BigDecimal minPrice, java.math.BigDecimal maxPrice);

    // Buscar vehículo por VIN (debe ser único)
    Mono<Vehicle> findByVin(String vin);

    // Buscar vehículos por marca y modelo
    Flux<Vehicle> findByBrandIgnoreCaseAndModelIgnoreCase(String brand, String model);

    // Verificar si existe un vehículo con un VIN específico
    Mono<Boolean> existsByVin(String vin);
}