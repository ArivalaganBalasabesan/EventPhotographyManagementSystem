package com.shutterwave.service;

import com.shutterwave.model.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerService {
    Customer registerCustomer(Customer customer);
    Optional<Customer> findById(Long id);
    Optional<Customer> findByEmail(String email);
    List<Customer> getAllCustomers();
}
