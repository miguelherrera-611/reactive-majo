package com.automotive.vehicleapi.controller;

import com.automotive.vehicleapi.model.Vehicle;
import com.automotive.vehicleapi.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/vehicles")
@CrossOrigin(origins = "*") // Para permitir peticiones desde el frontend
public class VehicleController {

    private final VehicleService vehicleService;

    @Autowired
    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // GET /api/v1/vehicles - Obtener todos los vehículos
    @GetMapping
    public Flux<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    // GET /api/v1/vehicles/{id} - Obtener vehículo por ID
    @GetMapping("/{id}")
    public Mono<ResponseEntity<Vehicle>> getVehicleById(@PathVariable Long id) {
        return vehicleService.getVehicleById(id)
                .map(vehicle -> ResponseEntity.ok(vehicle))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // POST /api/v1/vehicles - Crear nuevo vehículo
    @PostMapping
    public Mono<ResponseEntity<Vehicle>> createVehicle(@Valid @RequestBody Vehicle vehicle) {
        return vehicleService.createVehicle(vehicle)
                .map(savedVehicle -> ResponseEntity.status(HttpStatus.CREATED).body(savedVehicle))
                .onErrorReturn(ResponseEntity.badRequest().build());
    }

    // PUT /api/v1/vehicles/{id} - Actualizar vehículo
    @PutMapping("/{id}")
    public Mono<ResponseEntity<Vehicle>> updateVehicle(@PathVariable Long id,
                                                       @Valid @RequestBody Vehicle vehicle) {
        return vehicleService.updateVehicle(id, vehicle)
                .map(updatedVehicle -> ResponseEntity.ok(updatedVehicle))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // DELETE /api/v1/vehicles/{id} - Eliminar vehículo
    @DeleteMapping("/{id}")
    public Mono<ResponseEntity<Void>> deleteVehicle(@PathVariable Long id) {
        return vehicleService.deleteVehicle(id)
                .then(Mono.just(ResponseEntity.noContent().<Void>build()))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // GET /api/v1/vehicles/brand/{brand} - Buscar por marca
    @GetMapping("/brand/{brand}")
    public Flux<Vehicle> getVehiclesByBrand(@PathVariable String brand) {
        return vehicleService.getVehiclesByBrand(brand);
    }

    // GET /api/v1/vehicles/model/{model} - Buscar por modelo
    @GetMapping("/model/{model}")
    public Flux<Vehicle> getVehiclesByModel(@PathVariable String model) {
        return vehicleService.getVehiclesByModel(model);
    }

    // GET /api/v1/vehicles/year/{year} - Buscar por año
    @GetMapping("/year/{year}")
    public Flux<Vehicle> getVehiclesByYear(@PathVariable Integer year) {
        return vehicleService.getVehiclesByYear(year);
    }

    // GET /api/v1/vehicles/status/{status} - Buscar por estado
    @GetMapping("/status/{status}")
    public Flux<Vehicle> getVehiclesByStatus(@PathVariable Vehicle.VehicleStatus status) {
        return vehicleService.getVehiclesByStatus(status);
    }

    // GET /api/v1/vehicles/price-range?min={min}&max={max} - Buscar por rango de precio
    @GetMapping("/price-range")
    public Flux<Vehicle> getVehiclesByPriceRange(@RequestParam BigDecimal min,
                                                 @RequestParam BigDecimal max) {
        return vehicleService.getVehiclesByPriceRange(min, max);
    }

    // GET /api/v1/vehicles/vin/{vin} - Buscar por VIN
    @GetMapping("/vin/{vin}")
    public Mono<ResponseEntity<Vehicle>> getVehicleByVin(@PathVariable String vin) {
        return vehicleService.getVehicleByVin(vin)
                .map(vehicle -> ResponseEntity.ok(vehicle))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    // GET /api/v1/vehicles/search?brand={brand}&model={model} - Buscar por marca y modelo
    @GetMapping("/search")
    public Flux<Vehicle> getVehiclesByBrandAndModel(@RequestParam String brand,
                                                    @RequestParam String model) {
        return vehicleService.getVehiclesByBrandAndModel(brand, model);
    }

    // GET /api/v1/vehicles/exists/vin/{vin} - Verificar si existe un VIN
    @GetMapping("/exists/vin/{vin}")
    public Mono<ResponseEntity<Boolean>> checkVinExists(@PathVariable String vin) {
        return vehicleService.existsByVin(vin)
                .map(exists -> ResponseEntity.ok(exists));
    }
}