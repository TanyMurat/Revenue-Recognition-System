package org.example.revenuerecognitionsystem.service;


import org.example.revenuerecognitionsystem.dto.address.AddressRequest;
import org.example.revenuerecognitionsystem.dto.customer.*;
import org.example.revenuerecognitionsystem.exception.ConflictException;
import org.example.revenuerecognitionsystem.exception.NotFoundException;
import org.example.revenuerecognitionsystem.mapper.customer.CustomerMapper;
import org.example.revenuerecognitionsystem.model.address.Address;
import org.example.revenuerecognitionsystem.model.customer.Company;
import org.example.revenuerecognitionsystem.model.customer.Customer;
import org.example.revenuerecognitionsystem.model.customer.Individual;
import org.example.revenuerecognitionsystem.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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


    @Transactional
    public CompanyResponse updateCompany(Long Id, UpdateCompanyRequest companyRequest)
    {
        Company company = customerRepository.findCompanyById(Id).
                orElseThrow(() -> new NotFoundException("Company with id: " + Id + "not found!"));


        applyCompanyChanges(company, companyRequest);

        return customerMapper.toCompanyResponse(company);


    }


    private void applyCompanyChanges(Company company, UpdateCompanyRequest request) {
        if (request.name() != null) company.setName(request.name());
        if (request.email() != null) company.setEmail(request.email());
        if (request.phoneNumber() != null) company.setPhoneNumber(request.phoneNumber());

        if (request.address() != null) {
            applyAddressChanges(company.getAddress(), request.address());   // same helper as before
        }
    }





    @Transactional
    public IndividualResponse updateIndividual(Long Id,UpdateIndividualRequest individualRequest)
    {

        Individual individual = customerRepository.findIndividualById(Id).
                orElseThrow(() -> new NotFoundException(
                        "Individual with id: " + Id + " not found!"));;



        if(individual.getDeletedDate() != null)
        {
            throw new NotFoundException(
                    "Individual with id: " + Id + " has been deleted!");
        }

        applyIndividualChanges(individual, individualRequest);

        return customerMapper.toIndividualResponse(individual);

    }


    private void applyIndividualChanges(Individual individual, UpdateIndividualRequest request) {
        if (request.firstName() != null) individual.setFirstName(request.firstName());
        if (request.lastName() != null) individual.setLastName(request.lastName());
        if (request.email() != null) individual.setEmail(request.email());
        if (request.phoneNumber() != null) individual.setPhoneNumber(request.phoneNumber());

        if (request.address() != null) {
            applyAddressChanges(individual.getAddress(), request.address());
        }
    }

    private void applyAddressChanges(Address address, AddressRequest request) {
        if (request.street() != null) address.setStreet(request.street());
        if (request.number() != null) address.setNumber(request.number());
        if (request.city() != null) address.setCity(request.city());
    }


    @Transactional
    public void deleteIndividualCustomer(Long Id)
    {
        Individual individual = customerRepository.findIndividualById(Id).
                orElseThrow(() -> new NotFoundException("Individual with id: " + Id + " not found!"));



        individual.softDelete();

    }










}
