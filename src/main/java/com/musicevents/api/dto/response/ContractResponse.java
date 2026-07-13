package com.musicevents.api.dto.response;

import com.musicevents.api.entity.ContractStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class ContractResponse {

    private Long id;
    private ContractStatus status;
    private BigDecimal fee;
    private String notes;

    private Long eventId;
    private String eventName;

    private Long artistId;
    private String artistName;

    private Long bandId;
    private String bandName;

    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
