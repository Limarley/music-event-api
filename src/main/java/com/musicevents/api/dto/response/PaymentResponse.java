package com.musicevents.api.dto.response;

import com.musicevents.api.entity.PaymentMethod;
import com.musicevents.api.entity.PaymentStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class PaymentResponse {

    private Long id;
    private PaymentStatus status;
    private PaymentMethod method;
    private BigDecimal amount;
    private String reference;

    private Long contractId;
    private String eventName;

    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
