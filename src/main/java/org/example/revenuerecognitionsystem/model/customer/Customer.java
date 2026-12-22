package org.example.revenuerecognitionsystem.model.customer;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.revenuerecognitionsystem.model.address.Address;

import java.time.LocalDate;

@Entity
@Table(name = "customer")
@Inheritance(strategy = InheritanceType.JOINED)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
public abstract class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Setter
    @Column(nullable = false, length = 100)
    private String email;


    @Setter
    @Column(name = "phone_number",nullable = false,length = 20)
    private String phoneNumber;



    @Setter
    @ManyToOne(fetch = FetchType.LAZY,optional = false,cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "address_id")
    private Address address;


    @Column(name = "deleted_date")
    private LocalDate deletedDate;


    protected Customer(String email, String phoneNumber, Address address) {
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
    }










}
