package com.musicevents.api.service;

import com.musicevents.api.dto.request.PaymentRequest;
import com.musicevents.api.dto.response.PaymentResponse;
import com.musicevents.api.entity.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PaymentService {

    PaymentResponse create(PaymentRequest request);

    PaymentResponse findById(Long id);

    Page<PaymentResponse> findAll(Pageable pageable);

    Page<PaymentResponse> findByContract(Long contractId, Pageable pageable);

    PaymentResponse update(Long id, PaymentRequest request);

    PaymentResponse updateStatus(Long id, PaymentStatus status);

    void delete(Long id);
}
