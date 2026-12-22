package org.example.revenuerecognitionsystem.dto.address;

public record AddressRequest(
        String street,
        String number,
        String city
) {
}
