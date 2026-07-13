package com.musicevents.api.repository;

import com.musicevents.api.entity.Payment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByIdAndActiveTrue(Long id);

    Page<Payment> findAllByActiveTrue(Pageable pageable);

    Page<Payment> findAllByActiveTrueAndContractId(Long contractId, Pageable pageable);
}
