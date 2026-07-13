package com.musicevents.api.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ContractRequest {

    @NotNull(message = "Event ID is required")
    private Long eventId;

    private Long artistId;

    private Long bandId;

    @NotNull(message = "Fee is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Fee must be zero or greater")
    private BigDecimal fee;

    private String notes;
}
