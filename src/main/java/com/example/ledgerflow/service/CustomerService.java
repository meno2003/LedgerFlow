package com.example.ledgerflow.service;

import com.example.ledgerflow.entity.Customer;
import com.example.ledgerflow.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
private final CustomerRepository customerRepository;

public CustomerService(CustomerRepository customerRepository){

    this.customerRepository = customerRepository;
}

public Customer createCustomer(String firstName, String lastName, String email, String passwordHash){
    Customer customer = new Customer();

    customer.setFirstName(firstName);
    customer.setLastName(lastName);
    customer.setEmail(email);
    customer.setPasswordHash(passwordHash);

    return customerRepository.save(customer);
}

public List<Customer> getAllCustomers() {
    return customerRepository.findAll();
}
public Optional<Customer> getCustomerById(Long id) {
    return customerRepository.findById(id);
}


}
