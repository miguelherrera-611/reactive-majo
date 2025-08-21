package com.automotive.vehicleapi.service;

import com.automotive.vehicleapi.model.Vehicle;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

public interface VehicleService {

    // Operaciones CRUD básicas
    Flux<Vehicle> getAllVehicles();

    Mono<Vehicle> getVehicleById(Long id);

    Mono<Vehicle> createVehicle(Vehicle vehicle);

    Mono<Vehicle> updateVehicle(Long id, Vehicle vehicle);

    Mono<Void> deleteVehicle(Long id);

    // Operaciones de búsqueda
    Flux<Vehicle> getVehiclesByBrand(String brand);

    Flux<Vehicle> getVehiclesByModel(String model);

    Flux<Vehicle> getVehiclesByYear(Integer year);

    Flux<Vehicle> getVehiclesByStatus(Vehicle.VehicleStatus status);

    Flux<Vehicle> getVehiclesByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);

    Mono<Vehicle> getVehicleByVin(String vin);

    Flux<Vehicle> getVehiclesByBrandAndModel(String brand, String model);

    // Operaciones de validación
    Mono<Boolean> existsByVin(String vin);
}