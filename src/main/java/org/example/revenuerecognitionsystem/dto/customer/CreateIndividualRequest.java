package org.example.revenuerecognitionsystem.dto.customer;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.example.revenuerecognitionsystem.dto.address.AddressRequest;

public record CreateIndividualRequest(

        @NotBlank @Size(max = 50) String firstName,
        @NotBlank @Size(max = 50) String lastName,
        @NotBlank @Pattern(regexp = "\\d{11}", message = "PESEL must be exactly 11 digits!") String pesel,
        @NotBlank @Email @Size(max = 100) String email,
        @NotBlank @Pattern(regexp = "\\+[1-9]\\d{8,14}", message = "Phone number must have 9-15 digits")
        String phoneNumber,

        @NotNull @Valid
        AddressRequest address


){}







