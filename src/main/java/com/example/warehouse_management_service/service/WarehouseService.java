package com.example.warehouse_management_service.service;

import com.example.warehouse_management_service.domain.Warehouse;
import com.example.warehouse_management_service.repository.WarehouseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;

    public WarehouseService(WarehouseRepository warehouseRepository) {
        this.warehouseRepository = warehouseRepository;
    }

    public List<Warehouse> getWarehousesNonOptimized() {
        return warehouseRepository.findAllWithNPlus1Problem();
    }

    public List<Warehouse> getWarehousesOptimized() {
        return warehouseRepository.findAllOptimized();
    }

    @Transactional
    public Warehouse createWarehouse(Warehouse warehouse) {
        if (warehouse.getProducts() != null) {
            warehouse.getProducts().forEach(product -> product.setWarehouse(warehouse));
        }
        return warehouseRepository.save(warehouse);
    }
}