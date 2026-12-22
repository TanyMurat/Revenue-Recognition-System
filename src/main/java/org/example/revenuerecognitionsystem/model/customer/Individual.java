package org.example.revenuerecognitionsystem.model.customer;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.revenuerecognitionsystem.model.address.Address;

import java.time.LocalDate;

@Entity
@Getter
@Table(name = "individual")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@PrimaryKeyJoinColumn(name = "customer_id")
public class Individual extends Customer{

    @Setter
    @Column(name = "first_name",nullable = false,length = 50)
    private String firstName;


    @Setter
    @Column(name = "last_name",nullable = false,length = 50)
    private String lastName;


    @Column(nullable = false,length = 11,unique = true,updatable = false)
    private String pesel;


    public Individual(String firstName, String lastName, String pesel,
                      String email, String phoneNumber, Address address) {
        super(email, phoneNumber, address);
        this.firstName = firstName;
        this.lastName = lastName;
        this.pesel = pesel;
    }



}
