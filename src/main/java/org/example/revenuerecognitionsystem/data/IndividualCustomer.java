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
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@PrimaryKeyJoinColumn(name = "customer_id")
public class IndividualCustomer extends Customer{


    @Column(name = "PESEL",unique = true,length = 11)
    private String pesel;

    @Column(nullable = false)
    private String firstName;


    @Column(nullable = false)
    private String lastName;


    public IndividualCustomer(String firstName, String lastName, String pesel,
                              String email, Address address, String phoneNumber) {
        super(email, address, phoneNumber);
        this.firstName = firstName;
        this.lastName = lastName;
        this.pesel = pesel;
    }


}
