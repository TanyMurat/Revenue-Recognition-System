package org.example.revenuerecognitionsystem.repository;

import org.example.revenuerecognitionsystem.model.customer.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {


    @Query("SELECT Count(I) > 0 FROM Individual I WHERE I.pesel = :pesel")
    boolean existByPesel(String pesel);


    @Query("SELECT COUNT(C) > 0 FROM Company C WHERE C.krs = :krs")
    boolean existsByKrs(String krs);




}
