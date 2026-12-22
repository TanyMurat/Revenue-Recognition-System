package org.example.revenuerecognitionsystem.service;


import org.example.revenuerecognitionsystem.dto.customer.CompanyResponse;
import org.example.revenuerecognitionsystem.dto.customer.CreateCompanyRequest;
import org.example.revenuerecognitionsystem.dto.customer.CreateIndividualRequest;
import org.example.revenuerecognitionsystem.dto.customer.IndividualResponse;
import org.example.revenuerecognitionsystem.exception.ConflictException;
import org.example.revenuerecognitionsystem.mapper.customer.CustomerMapper;
import org.example.revenuerecognitionsystem.model.customer.Company;
import org.example.revenuerecognitionsystem.model.customer.Individual;
import org.example.revenuerecognitionsystem.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    private final CustomerMapper customerMapper;

    public CustomerService(CustomerRepository customerRepository,CustomerMapper customerMapper)
    {
        this.customerRepository = customerRepository;
        this.customerMapper = customerMapper;
    }



    public IndividualResponse createIndividual(CreateIndividualRequest individualRequest)
    {
        if (customerRepository.existByPesel(individualRequest.pesel())) {
            throw new ConflictException("A customer with PESEL " + individualRequest.pesel() + " already exists");
        }

        Individual individual  = customerMapper.toIndividual(individualRequest);

        Individual saved = customerRepository.save(individual);


        return customerMapper.toIndividualResponse(saved);


    }

    public CompanyResponse createCompany(CreateCompanyRequest companyRequest)
    {
        if(customerRepository.existsByKrs(companyRequest.krs()))
        {
            throw new ConflictException("A company with KRS " + companyRequest.krs() + " already exists");
        }

        Company company = customerMapper.toCompany(companyRequest);

        Company saved = customerRepository.save(company);

        return customerMapper.toCompanyResponse(saved);
    }







}
