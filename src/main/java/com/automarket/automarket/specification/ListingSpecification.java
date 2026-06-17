package com.automarket.automarket.specification;

import com.automarket.automarket.dto.ListingFilterRequest;
import com.automarket.automarket.entity.CarListing;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import java.util.ArrayList;
import java.util.List;

public class ListingSpecification {

    public static Specification<CarListing> filterBy(ListingFilterRequest filters) {
        return (Root<CarListing> root, CriteriaQuery<?> query, CriteriaBuilder cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // 1. Siempre mostrar anuncios activos
            predicates.add(cb.isTrue(root.get("isActive")));

            // 2. Filtro por marca
            if (filters.brand() != null && !filters.brand().isEmpty()) {
                predicates.add(cb.like(cb.lower(root.get("vehicle").get("brand")),
                        "%" + filters.brand().toLowerCase() + "%"));
            }

            // 3. Filtro por precio máximo
            if (filters.maxPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), filters.maxPrice()));
            }

            // 4. Filtro por año mínimo
            if (filters.minYear() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("vehicle").get("yearModel"), filters.minYear()));
            }

            // FIJATE EN ESTA LÍNEA: Tiene los corchetes
            Predicate and = cb.and(predicates.toArray(new Predicate[0])); return and;
        };
    }
}