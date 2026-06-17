package com.automarket.automarket.service;

import com.automarket.automarket.dto.ListingFilterRequest;
import com.automarket.automarket.dto.ListingRequest;
import com.automarket.automarket.entity.CarListing;

import java.util.List;

public interface ListingService {

    CarListing createListenig(ListingRequest listingRequest, String imagenName);
    List<CarListing> getAllActiveListings();
    List<CarListing> searchListings(ListingFilterRequest listingFilterRequest);
    void toggleFavorite(Long carListingId, String username);
}
