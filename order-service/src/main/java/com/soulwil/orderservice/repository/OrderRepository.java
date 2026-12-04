package com.soulwil.orderservice.repository;

import com.soulwil.orderservice.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderRepository extends JpaRepository<Order,Long> {
}
