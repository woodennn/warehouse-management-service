package com.example.warehouse_management_service.controller;

import com.example.warehouse_management_service.domain.Warehouse;
import com.example.warehouse_management_service.service.WarehouseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/warehouses")
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @GetMapping("/non-optimized")
    public ResponseEntity<List<Warehouse>> getWarehousesWithNPlus1() {
        return ResponseEntity.ok(warehouseService.getWarehousesNonOptimized());
    }

    @GetMapping("/optimized")
    public ResponseEntity<List<Warehouse>> getWarehousesOptimized() {
        return ResponseEntity.ok(warehouseService.getWarehousesOptimized());
    }

    @PostMapping
    public ResponseEntity<Warehouse> saveWarehouse(@RequestBody Warehouse warehouse) {
        Warehouse savedWarehouse = warehouseService.createWarehouse(warehouse);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedWarehouse);
    }
}