package com.musicevents.api.mapper;

import com.musicevents.api.dto.request.PaymentRequest;
import com.musicevents.api.dto.response.PaymentResponse;
import com.musicevents.api.entity.Contract;
import com.musicevents.api.entity.Payment;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    @NonNull
    public Payment toEntity(PaymentRequest request, Contract contract) {
        return Payment.builder()
                .contract(contract)
                .amount(request.getAmount())
                .method(request.getMethod())
                .reference(request.getReference())
                .build();
    }

    @NonNull
    public PaymentResponse toResponse(Payment payment) {
        return PaymentResponse.builder()
                .id(payment.getId())
                .status(payment.getStatus())
                .method(payment.getMethod())
                .amount(payment.getAmount())
                .reference(payment.getReference())
                .contractId(payment.getContract().getId())
                .eventName(payment.getContract().getEvent().getName())
                .active(payment.getActive())
                .createdAt(payment.getCreatedAt())
                .updatedAt(payment.getUpdatedAt())
                .build();
    }

    public void updateEntity(Payment payment, PaymentRequest request, Contract contract) {
        payment.setContract(contract);
        payment.setAmount(request.getAmount());
        payment.setMethod(request.getMethod());
        payment.setReference(request.getReference());
    }
}
