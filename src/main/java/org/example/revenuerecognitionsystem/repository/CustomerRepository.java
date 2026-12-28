package org.example.revenuerecognitionsystem.repository;

import org.example.revenuerecognitionsystem.model.customer.Company;
import org.example.revenuerecognitionsystem.model.customer.Customer;
import org.example.revenuerecognitionsystem.model.customer.Individual;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer,Long> {


    @Query("SELECT Count(I) > 0 FROM Individual I WHERE I.pesel = :pesel")
    boolean existByPesel(String pesel);


    @Query("SELECT COUNT(C) > 0 FROM Company C WHERE C.krs = :krs")
    boolean existsByKrs(String krs);





    @Query("SELECT i FROM Individual i WHERE i.id = :id")
    Optional<Individual> findIndividualById(Long id);


    @Query("SELECT C FROM Company C WHERE C.id = :id")
    Optional<Company> findCompanyById(Long id);
}
