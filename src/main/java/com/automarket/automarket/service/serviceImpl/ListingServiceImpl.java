package com.automarket.automarket.service.serviceImpl;

import com.automarket.automarket.dto.ListingFilterRequest;
import com.automarket.automarket.dto.ListingRequest;
import com.automarket.automarket.entity.CarListing;
import com.automarket.automarket.entity.User;
import com.automarket.automarket.entity.Vehicle;
import com.automarket.automarket.repository.ListingRepository;
import com.automarket.automarket.repository.UserRepository;
import com.automarket.automarket.repository.VehicleRepository;
import com.automarket.automarket.service.ListingService;
import com.automarket.automarket.specification.ListingSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListingServiceImpl implements ListingService {
    private final ListingRepository listingRepository;
    private final VehicleRepository vehicleRepository;
    private  final UserRepository userRepository;

    @Override
    public CarListing  createListenig(ListingRequest request, String imagenNamw){
        String username= SecurityContextHolder.getContext().getAuthentication().getName();
       User user= userRepository.findByUsername(username)
               .orElseThrow(() -> new RuntimeException("Usuario no encontradp"));
        Vehicle vehicle= vehicleRepository.findById(request.vehicleId())
                .orElseThrow(()-> new RuntimeException("Vehiculo no encintrado"));

        CarListing listing = new CarListing();
        listing.setVehicle(vehicle);
        listing.setPrice(request.price());
        listing.setDescription(request.description());
        listing.setMileage(request.mileage());
        listing.setImageUrl(imagenNamw);
        listing.setIsActive(true);
        return listingRepository.save(listing);
    }

    @Override
    public List<CarListing> getAllActiveListings(){
        return listingRepository.findAll().stream()
                .filter(CarListing::getIsActive)
                .toList();
    }

    @Override
    public List<CarListing> searchListings(ListingFilterRequest filters){
        return  listingRepository.findAll(ListingSpecification.filterBy(filters));

    }

    @Override
    @Transactional
    public void toggleFavorite(Long carListingId, String username){
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        CarListing carListing = listingRepository.findById(carListingId)
                .orElseThrow(()-> new RuntimeException("Publicacion no encontrada"));
        if (user.getFavoriteCars().contains(carListing)){
            user.getFavoriteCars().remove(carListing);
        }else {
            user.getFavoriteCars().add(carListing);
        }
        userRepository.save(user);

    }

}
