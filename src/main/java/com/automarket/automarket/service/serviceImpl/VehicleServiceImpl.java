package com.automarket.automarket.service.serviceImpl;

import com.automarket.automarket.dto.VehicleRequest;
import com.automarket.automarket.entity.Vehicle;
import com.automarket.automarket.repository.VehicleRepository;
import com.automarket.automarket.service.VehicleService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.CreateBucketRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.util.List;


@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

private final VehicleRepository vehicleRepository;
private final S3Client s3Client;
private final String bucketName = "automarket-photos";

@Override
    public Vehicle save(VehicleRequest request){

    Vehicle vehicle = new Vehicle();
    vehicle.setBrand(request.brand());
    vehicle.setModel(request.model());
    vehicle.setYearModel(request.yearModel());
    vehicle.setVin(request.vin());
    vehicle.setColor(request.color());
    vehicle.setTransmission(request.transmission());
    vehicle.setStatus("DISPONIBLE");
    return vehicleRepository.save(vehicle);



}
@Override
    public List<Vehicle> findAll(){

    return vehicleRepository.findAll();

}

    @Override
    public String uploadFile(MultipartFile file) throws IOException {
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        s3Client.putObject(PutObjectRequest.builder()
                        .bucket(bucketName)
                        .key(fileName)
                        .contentType(file.getContentType())
                        .build(),
                RequestBody.fromBytes(file.getBytes()));

        return fileName;
    }

    @PostConstruct
    public void initializeBucket() {
        try {
            s3Client.createBucket(CreateBucketRequest.builder()
                    .bucket(bucketName)
                    .build());
        } catch (Exception e) {
            // Si ya existe, no pasa nada
        }
    }

}
