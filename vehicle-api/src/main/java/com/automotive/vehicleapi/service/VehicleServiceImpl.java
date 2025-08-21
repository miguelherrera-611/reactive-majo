package com.automotive.vehicleapi.service;

import com.automotive.vehicleapi.model.Vehicle;
import com.automotive.vehicleapi.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;

    @Autowired
    public VehicleServiceImpl(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    @Override
    public Flux<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Override
    public Mono<Vehicle> getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Vehicle not found with id: " + id)));
    }

    @Override
    public Mono<Vehicle> createVehicle(Vehicle vehicle) {
        // Validar que el VIN no exista si se proporciona
        if (vehicle.getVin() != null && !vehicle.getVin().isEmpty()) {
            return vehicleRepository.existsByVin(vehicle.getVin())
                    .flatMap(exists -> {
                        if (exists) {
                            return Mono.error(new RuntimeException("Vehicle with VIN " + vehicle.getVin() + " already exists"));
                        }
                        vehicle.setCreatedAt(LocalDateTime.now());
                        vehicle.setUpdatedAt(LocalDateTime.now());
                        return vehicleRepository.save(vehicle);
                    });
        } else {
            vehicle.setCreatedAt(LocalDateTime.now());
            vehicle.setUpdatedAt(LocalDateTime.now());
            return vehicleRepository.save(vehicle);
        }
    }

    @Override
    public Mono<Vehicle> updateVehicle(Long id, Vehicle vehicleRequest) {
        return vehicleRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Vehicle not found with id: " + id)))
                .flatMap(existingVehicle -> {
                    // Actualizar campos
                    if (vehicleRequest.getBrand() != null) {
                        existingVehicle.setBrand(vehicleRequest.getBrand());
                    }
                    if (vehicleRequest.getModel() != null) {
                        existingVehicle.setModel(vehicleRequest.getModel());
                    }
                    if (vehicleRequest.getYear() != null) {
                        existingVehicle.setYear(vehicleRequest.getYear());
                    }
                    if (vehicleRequest.getColor() != null) {
                        existingVehicle.setColor(vehicleRequest.getColor());
                    }
                    if (vehicleRequest.getPrice() != null) {
                        existingVehicle.setPrice(vehicleRequest.getPrice());
                    }
                    if (vehicleRequest.getEngineType() != null) {
                        existingVehicle.setEngineType(vehicleRequest.getEngineType());
                    }
                    if (vehicleRequest.getFuelType() != null) {
                        existingVehicle.setFuelType(vehicleRequest.getFuelType());
                    }
                    if (vehicleRequest.getTransmission() != null) {
                        existingVehicle.setTransmission(vehicleRequest.getTransmission());
                    }
                    if (vehicleRequest.getMileage() != null) {
                        existingVehicle.setMileage(vehicleRequest.getMileage());
                    }
                    if (vehicleRequest.getVin() != null) {
                        existingVehicle.setVin(vehicleRequest.getVin());
                    }
                    if (vehicleRequest.getStatus() != null) {
                        existingVehicle.setStatus(vehicleRequest.getStatus());
                    }

                    existingVehicle.setUpdatedAt(LocalDateTime.now());
                    return vehicleRepository.save(existingVehicle);
                });
    }

    @Override
    public Mono<Void> deleteVehicle(Long id) {
        return vehicleRepository.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Vehicle not found with id: " + id)))
                .flatMap(vehicle -> vehicleRepository.deleteById(id));
    }

    @Override
    public Flux<Vehicle> getVehiclesByBrand(String brand) {
        return vehicleRepository.findByBrandIgnoreCase(brand);
    }

    @Override
    public Flux<Vehicle> getVehiclesByModel(String model) {
        return vehicleRepository.findByModelIgnoreCase(model);
    }

    @Override
    public Flux<Vehicle> getVehiclesByYear(Integer year) {
        return vehicleRepository.findByYear(year);
    }

    @Override
    public Flux<Vehicle> getVehiclesByStatus(Vehicle.VehicleStatus status) {
        return vehicleRepository.findByStatus(status);
    }

    @Override
    public Flux<Vehicle> getVehiclesByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return vehicleRepository.findByPriceBetween(minPrice, maxPrice);
    }

    @Override
    public Mono<Vehicle> getVehicleByVin(String vin) {
        return vehicleRepository.findByVin(vin)
                .switchIfEmpty(Mono.error(new RuntimeException("Vehicle not found with VIN: " + vin)));
    }

    @Override
    public Flux<Vehicle> getVehiclesByBrandAndModel(String brand, String model) {
        return vehicleRepository.findByBrandIgnoreCaseAndModelIgnoreCase(brand, model);
    }

    @Override
    public Mono<Boolean> existsByVin(String vin) {
        return vehicleRepository.existsByVin(vin);
    }
}