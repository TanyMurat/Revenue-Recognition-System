package org.example.revenuerecognitionsystem.dto.customer;

import org.example.revenuerecognitionsystem.dto.address.AddressResponse;

public record IndividualResponse(
        Long id,
        String firstName,
        String lastName,
        String pesel,
        String email,
        String phoneNumber,
        AddressResponse address
) {
}