package com.musicevents.api.dto.response;

import com.musicevents.api.entity.EventStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class EventResponse {

    private Long id;
    private String name;
    private String description;
    private LocalDateTime eventDate;
    private EventStatus status;
    private BigDecimal ticketPrice;
    private Integer totalTickets;

    private Long venueId;
    private String venueName;
    private String venueCity;

    private Long producerId;
    private String producerName;

    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
