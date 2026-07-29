package com.foodorder.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodorder.management.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer>{

}
