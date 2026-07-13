package com.musicevents.api.dto.response;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class BandResponse {

    private Long id;
    private String name;
    private String genre;
    private Integer formationYear;
    private String bio;
    private String email;
    private String phone;
    private BigDecimal feePerShow;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
