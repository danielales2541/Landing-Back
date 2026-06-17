package com.automarket.automarket.controller;

import com.automarket.automarket.dto.ListingRequest;
import com.automarket.automarket.dto.VehicleRequest;
import com.automarket.automarket.entity.CarListing;
import com.automarket.automarket.entity.Vehicle;
import com.automarket.automarket.service.ListingService;
import com.automarket.automarket.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
@Tag(name = "Vehicles", description = "Gestión del inventario de autos")
public class VehicleController {

    private final VehicleService vehicleService;
    private final ListingService listingService;
    @PostMapping
    @Operation(summary = "Registrar vehículo", description = "Requiere Token JWT")
        public ResponseEntity<Vehicle> create(@RequestBody VehicleRequest request){
            return  ResponseEntity.ok(vehicleService.save(request));

    }


    @GetMapping
    @Operation(summary = "Listar inventario", description = "Retorna todos los autos registrados")
    public ResponseEntity<List<Vehicle>> getAll(){
        return ResponseEntity.ok(vehicleService.findAll());
    }

    @PostMapping(value = "/create", consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
    public ResponseEntity<CarListing> createListing(@RequestPart("listing")ListingRequest listingRequest, @RequestPart("image")MultipartFile image) throws IOException{
        String imageName= vehicleService.uploadFile(image);
        CarListing savedListing = listingService.createListenig(listingRequest, imageName);
        return new ResponseEntity<>(savedListing, HttpStatus.CREATED);

    }

}
