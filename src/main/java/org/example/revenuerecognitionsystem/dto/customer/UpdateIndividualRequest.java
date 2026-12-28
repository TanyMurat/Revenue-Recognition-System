package org.example.revenuerecognitionsystem.dto.customer;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.example.revenuerecognitionsystem.dto.address.AddressRequest;

public record UpdateIndividualRequest(

         @Size(max = 50)
         @Pattern(regexp = ".*\\S.*", message = "First name must not be blank")
         String firstName,

         @Size(max = 50)
         @Pattern(regexp = ".*\\S.*", message = "Last name must not be blank")
         String lastName,

         @Email @Size(min =1 ,max = 100)
        String email,


        @Pattern(regexp = "\\+[1-9]\\d{8,14}", message = "Phone number must have 9-15 digits")
        String phoneNumber,

         @Valid
        AddressRequest address
)
{
}
