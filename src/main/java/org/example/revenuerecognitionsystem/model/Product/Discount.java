package org.example.revenuerecognitionsystem.model.Product;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "discount")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Discount {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, length = 50)
    private String name;


    @Enumerated(EnumType.STRING)
    @Column(name = "applies_to",nullable = false,length = 20)
    private DiscountType appliesTo;


    @Column(name = "percent_value",nullable = false, precision = 5,scale = 2)
    private BigDecimal percentValue;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date", nullable = false)
    private LocalDate endDate;




    @ManyToMany(mappedBy = "discounts")
    private Set<SoftwareProduct> products = new HashSet<>();


    public Discount(String name, DiscountType appliesTo, BigDecimal percentValue,
                    LocalDate startDate, LocalDate endDate)
    {

        this.name = name;
        this.appliesTo = appliesTo;
        this.percentValue = percentValue;
        this.startDate = startDate;
        this.endDate = endDate;

    }





}
