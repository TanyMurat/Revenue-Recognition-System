package org.example.revenuerecognitionsystem.model.address;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "address")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Address {


    private static final String DELETED = "DELETED";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false,length = 100)
    private String street;


    @Column(nullable = false,name ="house_number",length = 10)
    private String number;

    @Column(nullable = false, length = 50)
    private String city;


    public Address(String street, String number, String city) {
        this.street = street;
        this.number = number;
        this.city = city;
    }

    public void softDelete() {
        this.street = DELETED;
        this.number = DELETED;
        this.city = DELETED;
    }

}
