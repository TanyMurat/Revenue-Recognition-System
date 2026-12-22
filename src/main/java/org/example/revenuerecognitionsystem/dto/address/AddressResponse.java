package org.example.revenuerecognitionsystem.dto.address;

public record AddressResponse(
        Long id,
        String street,
        String number,
        String city
) {
}