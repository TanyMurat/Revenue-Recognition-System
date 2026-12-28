package org.example.revenuerecognitionsystem.model.customer;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.revenuerecognitionsystem.exception.NotFoundException;
import org.example.revenuerecognitionsystem.model.address.Address;

import java.time.LocalDate;

@Entity
@Getter
@Table(name = "individual")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@PrimaryKeyJoinColumn(name = "customer_id")
public class Individual extends Customer{


    private static final String DELETED = "DELETED";


    @Setter
    @Column(name = "first_name",nullable = false,length = 50)
    private String firstName;


    @Setter
    @Column(name = "last_name",nullable = false,length = 50)
    private String lastName;


    @Column(nullable = false,length = 11,unique = true,updatable = false)
    private String pesel;


    @Column(name = "deleted_date")
    private LocalDate deletedDate;


    public void markAsDeleted() {
        this.deletedDate = LocalDate.now();
    }

    public Individual(String firstName, String lastName, String pesel,
                      String email, String phoneNumber, Address address) {
        super(email, phoneNumber, address);
        this.firstName = firstName;
        this.lastName = lastName;
        this.pesel = pesel;
    }


    public void softDelete() {
        if (deletedDate != null) {
            throw new NotFoundException(
                    "Individual with id: " + getId() + " has already been deleted!");
        }
        this.firstName = "DELETED";
        this.lastName = "DELETED";
        setEmail("DELETED");
        setPhoneNumber("DELETED");
        getAddress().softDelete();
        markAsDeleted();
    }




}
