package com.example.warehouse_management_service.repository;

import com.example.warehouse_management_service.domain.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {

    @Query("SELECT w FROM Warehouse w")
    List<Warehouse> findAllWithNPlus1Problem();

    @Query("SELECT w FROM Warehouse w LEFT JOIN FETCH w.products")
    List<Warehouse> findAllOptimized();
}