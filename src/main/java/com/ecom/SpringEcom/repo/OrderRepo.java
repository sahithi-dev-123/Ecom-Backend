package com.ecom.SpringEcom.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecom.SpringEcom.model.Orders;

@Repository
public interface OrderRepo extends JpaRepository<Orders, Integer>{
	
	Optional<Orders> findByOrderId(String orderId);

}
