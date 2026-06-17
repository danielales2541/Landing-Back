package com.automarket.automarket.repository;

import com.automarket.automarket.entity.ServiceOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceOrderRepository  extends JpaRepository<ServiceOrder, Long> {

    List<ServiceOrder> findByStatusNot(String starus);

}
