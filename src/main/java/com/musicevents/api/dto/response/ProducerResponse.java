package com.musicevents.api.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ProducerResponse {

    private Long id;
    private String name;
    private String companyName;
    private String cnpj;
    private String email;
    private String phone;
    private String bio;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
