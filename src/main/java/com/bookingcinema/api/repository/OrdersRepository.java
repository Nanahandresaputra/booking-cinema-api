package com.bookingcinema.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.OrdersEntity;

public interface OrdersRepository extends JpaRepository<OrdersEntity, String> {

}
