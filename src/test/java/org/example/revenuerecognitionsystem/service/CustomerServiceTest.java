package org.example.revenuerecognitionsystem.service;


import org.example.revenuerecognitionsystem.dto.customer.CreateCompanyRequest;
import org.example.revenuerecognitionsystem.dto.customer.CreateIndividualRequest;
import org.example.revenuerecognitionsystem.exception.ConflictException;
import org.example.revenuerecognitionsystem.mapper.customer.CustomerMapper;
import org.example.revenuerecognitionsystem.repository.CustomerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {


    @Mock
    private CustomerRepository customerRepository;


    @Mock
    private CustomerMapper mapper;


    @InjectMocks
    private CustomerService customerService;


    @Test
    void createIndividual_throwsConflict_whenPeselExists()
    {

        CreateIndividualRequest request = mock(CreateIndividualRequest.class);

        when(request.pesel()).thenReturn("90010112345");

        when(customerRepository.existByPesel("90010112345")).thenReturn(true);

        assertThatThrownBy(() -> customerService.createIndividual(request))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("90010112345");


        verify(customerRepository, never()).save(any());

    }

    @Test
    void createCompany_throwsConflict_whenKrsExists()
    {
        CreateCompanyRequest request = mock(CreateCompanyRequest.class);

        when(request.krs()).thenReturn("0000123456");

        when(customerRepository.existsByKrs("0000123456")).thenReturn(true);

        assertThatThrownBy(() -> customerService.createCompany(request))
                .isInstanceOf(ConflictException.class)
                .hasMessageContaining("0000123456");


        verify(customerRepository, never()).save(any());

    }
}
