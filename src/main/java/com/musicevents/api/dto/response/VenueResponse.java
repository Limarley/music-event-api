package com.musicevents.api.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class VenueResponse {

    private Long id;
    private String name;
    private String address;
    private String city;
    private String state;
    private Integer capacity;
    private String phone;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
