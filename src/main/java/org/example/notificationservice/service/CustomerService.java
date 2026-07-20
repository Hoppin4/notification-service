package org.example.notificationservice.service;

import org.example.notificationservice.dto.CustomerRequest;
import org.example.notificationservice.entity.Customer;
import org.example.notificationservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public Customer createCustomer(CustomerRequest request) {
        Customer customer = Customer.builder()
                .id(request.getId())
                .token(request.getToken())
                .build();

        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
}
