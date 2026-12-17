package org.example.revenuerecognitionsystem.model.Product;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "software_product")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class SoftwareProduct {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 50)
    private String name;

    @Column(nullable = false,length = 500)
    private String description;


    @Column(nullable = false,name = "current_version",length = 20)
    private String currentVersion;

    @Column(nullable = false, precision = 9, scale = 2)
    private BigDecimal price;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "category_id",nullable = false)
    private ProductCategory category;





    @ManyToMany
    @JoinTable(
            name = "software_discount",
            joinColumns = @JoinColumn(name = "software_product_id"),
            inverseJoinColumns = @JoinColumn(name = "discount_id")
    )
    private Set<Discount> discounts = new HashSet<>();


    public SoftwareProduct(String name, String description, String currentVersion,
                           BigDecimal price, ProductCategory category) {
        this.name = name;
        this.description = description;
        this.currentVersion = currentVersion;
        this.price = price;
        this.category = category;
    }


}
