package com.bookingcinema.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bookingcinema.api.entity.PaymentMethodEntity;

public interface PaymentMethodRepository extends JpaRepository<PaymentMethodEntity, String> {
    List<PaymentMethodEntity> findAllByStatus(Boolean status);
}
