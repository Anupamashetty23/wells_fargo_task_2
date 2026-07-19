package com.wellsfargo.counselor.sevice;

import com.wellsfargo.counselor.entity.customer;
import com.wellsfargo.counselor.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    // Constructor injection
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // ✅ Accepts Customer object directly
    public customer createCustomer(customer customer) {
        return customerRepository.save(customer);
    }

    public List<customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public customer getCustomerById(Long id) {
        return customerRepository.findById(id).orElse(null);
    }

    public void deleteCustomer(Long id) {
        customerRepository.deleteById(id);
    }
}
