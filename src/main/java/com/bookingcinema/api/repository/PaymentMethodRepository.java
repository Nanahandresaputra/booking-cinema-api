package com.bookingcinema.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.PaymentMethodEntity;

public interface PaymentMethodRepository extends JpaRepository<PaymentMethodEntity, String> {

}
