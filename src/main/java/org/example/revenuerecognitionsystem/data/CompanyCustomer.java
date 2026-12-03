package org.example.revenuerecognitionsystem.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.example.revenuerecognitionsystem.data.address.Address;

@Entity
@Getter
@PrimaryKeyJoinColumn(name = "customer_id")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class CompanyCustomer extends Customer {

    @Column(nullable = false, unique = true, length = 10, updatable = false)
    private String krs;

    @Column(nullable = false)
    private String companyName;

    public CompanyCustomer(String companyName, String krs,
                           String email, Address address, String phoneNumber) {
        super(email, address, phoneNumber);
        this.companyName = companyName;
        this.krs = krs;
    }
}