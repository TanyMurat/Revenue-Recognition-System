package org.example.revenuerecognitionsystem.controller;


import jakarta.validation.Valid;
import org.example.revenuerecognitionsystem.dto.customer.CompanyResponse;
import org.example.revenuerecognitionsystem.dto.customer.CreateCompanyRequest;
import org.example.revenuerecognitionsystem.dto.customer.CreateIndividualRequest;
import org.example.revenuerecognitionsystem.dto.customer.IndividualResponse;
import org.example.revenuerecognitionsystem.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {


    private CustomerService customerService;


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

        return ResponseEntity.created(URI.create("api/companies/" + response.id())).body(response);

    }





}
