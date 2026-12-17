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
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false,length = 100)
    private String street;


    @Column(nullable = false,name ="house_number",length = 10)
    private String number;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "city_id",nullable = false)
    private City city;


    public Address(String street, String number, City city) {
        this.street = street;
        this.number = number;
        this.city = city;
    }

}
