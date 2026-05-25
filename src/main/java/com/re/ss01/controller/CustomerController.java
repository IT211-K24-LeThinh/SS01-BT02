package com.re.ss01.controller;

import com.re.ss01.entity.Customer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final List<Customer> customers = new ArrayList<>();

    @PostMapping("/abc")
    public ResponseEntity<Customer> createOrUpdateCustomer(@RequestBody Customer customer) {
        if (customer == null) return ResponseEntity.badRequest().build();
        customers.add(customer);
        return new ResponseEntity<>(customer, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .map(c -> new ResponseEntity<>(c, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @PutMapping
    public ResponseEntity<Customer> updateCustomer(@RequestBody Customer customer) {
        Optional<Customer> existingCustomer = customers.stream()
                .filter(c -> c.getId().equals(customer.getId()))
                .findFirst();

        if (existingCustomer.isEmpty()) return  ResponseEntity.badRequest().build();

        Customer c = existingCustomer.get();
        c.setName(customer.getName());
        c.setEmail(customer.getEmail());
        return new ResponseEntity<>(c, HttpStatus.OK);
    }
}