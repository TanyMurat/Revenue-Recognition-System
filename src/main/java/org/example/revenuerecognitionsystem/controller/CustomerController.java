package org.example.revenuerecognitionsystem.controller;


import jakarta.validation.Valid;
import org.example.revenuerecognitionsystem.dto.customer.*;
import org.example.revenuerecognitionsystem.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {


    private final CustomerService customerService;


    public CustomerController(CustomerService customerService)
    {
        this.customerService = customerService;
    }


    @PostMapping("/individuals")
    public ResponseEntity<IndividualResponse> createIndividual(@Valid @RequestBody CreateIndividualRequest individualRequest)
    {
        IndividualResponse response =  customerService.createIndividual(individualRequest);

        return ResponseEntity.created(URI.create("/api/customers/" + response.id())).body(response);
    }


    @PostMapping("/companies")
    public ResponseEntity<CompanyResponse> createCompany(@Valid @RequestBody CreateCompanyRequest companyRequest)
    {
        CompanyResponse response = customerService.createCompany(companyRequest);

        return ResponseEntity.created(URI.create("/api/customers/" + response.id())).body(response);

    }

    @PatchMapping("/individuals/{id}")
    public ResponseEntity<IndividualResponse> updateIndividual(@PathVariable Long id,
                                                               @Valid @RequestBody
                                                               UpdateIndividualRequest updateIndividualRequest)
    {

        IndividualResponse response = customerService.updateIndividual(id,updateIndividualRequest);


        return ResponseEntity.ok(response);

    }


    @PatchMapping("/companies{id}")
    public ResponseEntity<CompanyResponse> updateCompany(@PathVariable Long id,
                                                         @Valid @RequestBody
                                                         UpdateCompanyRequest companyRequest)
    {
        CompanyResponse response = customerService.updateCompany(id,companyRequest);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/individuals/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id)
    {
        customerService.deleteIndividualCustomer(id);
        return ResponseEntity.noContent().build();
    }







}
