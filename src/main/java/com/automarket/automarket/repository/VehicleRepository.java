package com.automarket.automarket.repository;

import com.automarket.automarket.entity.Vehicle;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    //para ver todos los carros de un cliente especifico;
    List<Vehicle> findByOwnerId(Long ownerId);

    //para buscar un carro por su placa o numero de serie (VIN)
    List<Vehicle> findByVinContaining(String vin);


}
