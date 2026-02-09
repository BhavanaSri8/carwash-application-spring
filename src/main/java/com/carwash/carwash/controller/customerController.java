package com.carwash.carwash.controller;

import com.carwash.carwash.models.customer;
import com.carwash.carwash.repository.customerRepo;
import com.carwash.carwash.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/customers")
public class customerController {

    @Autowired
    private CustomerService service;

    @PostMapping
    public customer create(@RequestBody customer customer) {
        return service.create(customer);
    }

    @GetMapping
    public List<customer> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public customer getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public customer update(@PathVariable Long id,
                           @RequestBody customer customer) {
        return service.update(id, customer);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Customer deleted successfully";
    }
}
