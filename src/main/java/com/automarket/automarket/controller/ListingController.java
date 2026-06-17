package com.automarket.automarket.controller;

import com.automarket.automarket.dto.ListingFilterRequest;
import com.automarket.automarket.dto.ListingRequest;
import com.automarket.automarket.dto.LoginRequest;
import com.automarket.automarket.entity.CarListing;
import com.automarket.automarket.service.ListingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/listings")
@RequiredArgsConstructor
@Tag(name = "Listings", description = "Publicaciones de venta de autos")
public class ListingController {
    private final ListingService listingService;

    @PostMapping
    @Operation(summary = "Crear anuncio", description = "Publica un vehículo existente para su venta")
    public ResponseEntity<CarListing> create(@RequestBody ListingRequest request){

        return ResponseEntity.ok(listingService.createListenig(request, null));

    }

    @GetMapping
    @Operation(summary = "Ver mercado", description = "Lista todos los autos en venta actualmente")
    public ResponseEntity<List<CarListing>> getAll(){
        return ResponseEntity.ok(listingService.getAllActiveListings());
    }

    @GetMapping("/search")
    @Operation(summary = "Buscador dinámico", description = "Filtra por marca, precio y año")
    public ResponseEntity<List<CarListing>> search(ListingFilterRequest filters){
        return ResponseEntity.ok(listingService.searchListings(filters));
    }

    @GetMapping("/{id}/favorite")
    public ResponseEntity<String> toggleFavorite(@PathVariable Long id){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        listingService.toggleFavorite(id, username);
        return ResponseEntity.ok("Operacion de favoritos realizada con exito ");
    }
}
