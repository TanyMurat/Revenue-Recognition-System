package org.example.revenuerecognitionsystem.dto.customer;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.example.revenuerecognitionsystem.dto.address.AddressRequest;

public record CreateCompanyRequest(

        @NotBlank @Size(max = 100)
        String name,

        @NotBlank
        @Pattern(regexp = "\\d{10}", message = "KRS must be exactly 10 digits")
        String krs,

        @NotBlank @Email @Size(max = 100)
        String email,

        @NotBlank
        @Pattern(regexp = "\\+[1-9]\\d{8,14}", message = "Phone number must have 9-15 digits")
        String phoneNumber,

        @NotNull @Valid
        AddressRequest address


) {
}
