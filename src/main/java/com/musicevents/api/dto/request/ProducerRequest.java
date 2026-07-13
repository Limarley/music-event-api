package com.musicevents.api.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ProducerRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @Size(max = 150, message = "Company name must be at most 150 characters")
    private String companyName;

    @Pattern(regexp = "^\\d{2}\\.?\\d{3}\\.?\\d{3}/?\\d{4}-?\\d{2}$",
             message = "CNPJ must be a valid format (e.g. 12.345.678/0001-90)")
    private String cnpj;

    @Email(message = "Email must be a valid address")
    private String email;

    @Pattern(regexp = "^\\+?[0-9\\s\\-()]{8,20}$", message = "Phone must be a valid number")
    private String phone;

    @Size(max = 2000, message = "Bio must be at most 2000 characters")
    private String bio;
}
