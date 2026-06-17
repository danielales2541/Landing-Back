package com.automarket.automarket.service;

import com.automarket.automarket.dto.VehicleRequest;
import com.automarket.automarket.entity.Vehicle;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface VehicleService {


    Vehicle save(VehicleRequest vehicleRequest);

    List<Vehicle> findAll();

    String uploadFile(MultipartFile file) throws IOException;
}
