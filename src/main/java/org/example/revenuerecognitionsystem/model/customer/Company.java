package org.example.revenuerecognitionsystem.model.customer;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.revenuerecognitionsystem.exception.CompanyDeletionException;
import org.example.revenuerecognitionsystem.model.address.Address;

import java.time.LocalDate;

@Entity
@Table(name = "company")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@PrimaryKeyJoinColumn(name = "customer_id")
public class Company extends Customer {


    @Setter
    @Column(nullable = false,length = 100)
    private String name;

    @Column(nullable = false, length = 10, unique = true, updatable = false)
    private String krs;


    public Company(String name, String krs, String email, String phoneNumber, Address address) {
        super(email, phoneNumber, address);
        this.name = name;
        this.krs = krs;
    }


}
