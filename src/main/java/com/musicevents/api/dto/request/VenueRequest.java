package com.musicevents.api.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class VenueRequest {

    @NotBlank(message = "Name is required")
    @Size(max = 150, message = "Name must be at most 150 characters")
    private String name;

    @NotBlank(message = "Address is required")
    @Size(max = 255, message = "Address must be at most 255 characters")
    private String address;

    @NotBlank(message = "City is required")
    @Size(max = 100, message = "City must be at most 100 characters")
    private String city;

    @NotBlank(message = "State is required")
    @Size(min = 2, max = 2, message = "State must be a 2-letter code (e.g. SP, RJ)")
    private String state;

    @NotNull(message = "Capacity is required")
    @Min(value = 1, message = "Capacity must be at least 1")
    private Integer capacity;

    @Pattern(regexp = "^\\+?[0-9\\s\\-()]{8,20}$", message = "Phone must be a valid number")
    private String phone;
}
