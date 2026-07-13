package com.musicevents.api.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class BandRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Genre is required")
    @Size(max = 50, message = "Genre must be at most 50 characters")
    private String genre;

    @Min(value = 1900, message = "Formation year must be 1900 or later")
    @Max(value = 2100, message = "Formation year seems invalid")
    private Integer formationYear;

    @Size(max = 2000, message = "Bio must be at most 2000 characters")
    private String bio;

    @Email(message = "Email must be a valid address")
    private String email;

    @Pattern(regexp = "^\\+?[0-9\\s\\-()]{8,20}$", message = "Phone must be a valid number")
    private String phone;

    @DecimalMin(value = "0.0", inclusive = false, message = "Fee must be greater than zero")
    @Digits(integer = 8, fraction = 2, message = "Fee must have at most 8 integer digits and 2 decimal places")
    private BigDecimal feePerShow;
}
