package org.example.revenuerecognitionsystem.dto.customer;

import org.example.revenuerecognitionsystem.dto.address.AddressResponse;

public record CompanyResponse(
        Long id,
        String name,
        String krs,
        String email,
        String phoneNumber,
        AddressResponse address
) {
}