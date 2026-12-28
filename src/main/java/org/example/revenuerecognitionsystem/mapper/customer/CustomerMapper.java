package org.example.revenuerecognitionsystem.mapper.customer;


import org.example.revenuerecognitionsystem.dto.address.AddressResponse;
import org.example.revenuerecognitionsystem.dto.customer.CompanyResponse;
import org.example.revenuerecognitionsystem.dto.customer.CreateCompanyRequest;
import org.example.revenuerecognitionsystem.dto.customer.CreateIndividualRequest;
import org.example.revenuerecognitionsystem.dto.customer.IndividualResponse;
import org.example.revenuerecognitionsystem.model.address.Address;
import org.example.revenuerecognitionsystem.model.customer.Company;
import org.example.revenuerecognitionsystem.model.customer.Individual;
import org.springframework.stereotype.Component;

@Component
public  class CustomerMapper {

    public Individual toIndividual(CreateIndividualRequest individualRequest)
    {
        return new Individual(
                individualRequest.firstName(),
                individualRequest.lastName(),
                individualRequest.pesel(),
                individualRequest.email(),
                individualRequest.phoneNumber(),
                new Address(individualRequest.address().street(),individualRequest.address().number(),
                       individualRequest.address().city())

        );

    }

    public IndividualResponse toIndividualResponse(Individual individual)
    {
        return new IndividualResponse(
                individual.getId(),
                individual.getFirstName(),
                individual.getLastName(),
                individual.getPesel(),
                individual.getEmail(),
                individual.getPhoneNumber(),
                new AddressResponse(individual.getAddress().getId(),individual.getAddress().getStreet(),
                        individual.getAddress().getNumber(),individual.getAddress().getCity())
        );
    }



    public Company toCompany(CreateCompanyRequest companyRequest)
    {
        return new Company(
                companyRequest.name(),
                companyRequest.krs(),
                companyRequest.email(),
                companyRequest.phoneNumber(),
                new Address(companyRequest.address().street(),companyRequest.address().number(),
                        companyRequest.address().city())
        );

    }

    public CompanyResponse toCompanyResponse(Company company)
    {
        return new CompanyResponse(
                company.getId(),
                company.getName(),
                company.getKrs(),
                company.getEmail(),
                company.getPhoneNumber(),
                new AddressResponse(company.getAddress().getId(),company.getAddress().getStreet(),
                        company.getAddress().getNumber(),company.getAddress().getCity())
        );
    }












}
