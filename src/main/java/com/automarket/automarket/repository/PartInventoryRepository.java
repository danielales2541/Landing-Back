package com.automarket.automarket.repository;

import com.automarket.automarket.entity.PartInventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PartInventoryRepository  extends JpaRepository<PartInventory, Long> {
    //buscar refaciones por nombre(filtro
    List<PartInventory> findByPartNameContainingIgnoreCase(String name);
}
