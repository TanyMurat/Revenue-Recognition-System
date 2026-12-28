package org.example.revenuerecognitionsystem.dto.customer;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.example.revenuerecognitionsystem.dto.address.AddressRequest;

public record UpdateCompanyRequest(

         @Size(max = 100)
         @Pattern(regexp = ".*\\S.*")
        String name,

       @Email @Size(min = 1,max = 100)
        String email,


        @Pattern(regexp = "\\+[1-9]\\d{8,14}", message = "Phone number must have 9-15 digits")
        String phoneNumber,

         @Valid
        AddressRequest address

) {
}