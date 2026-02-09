package com.carwash.carwash.service;

import com.carwash.carwash.exception.ResourceNotFoundException;
import com.carwash.carwash.models.customer;
import com.carwash.carwash.repository.customerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private customerRepo repository;

    public customer create(customer customer) {
        customer.id = null;
        return repository.save(customer);
    }

    public List<customer> getAll() {
        return repository.findAll();
    }

    public customer getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + id));
    }


    public customer update(Long id, customer updated) {
        customer customer = getById(id);

        customer.name = updated.name;
        customer.phone = updated.phone;
        customer.area = updated.area;

        return repository.save(customer);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

