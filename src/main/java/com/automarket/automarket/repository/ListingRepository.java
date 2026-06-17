package com.automarket.automarket.repository;

import com.automarket.automarket.entity.CarListing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ListingRepository  extends JpaRepository<CarListing, Long>, JpaSpecificationExecutor<CarListing> {


    List<CarListing> findByIsActiveTrue();


    @Query("SELECT l FROM CarListing l JOIN l.favoritedBy u WHERE u.username= :username")
    List<CarListing> findFavoritesByUsername(@Param("username") String username);

}
