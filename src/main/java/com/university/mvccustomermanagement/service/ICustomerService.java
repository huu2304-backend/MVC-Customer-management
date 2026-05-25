package com.university.mvccustomermanagement.service;

import com.university.mvccustomermanagement.model.Customer;

import java.util.List;

public interface ICustomerService {
    List<Customer> findAll();
    void save(Customer customer);
    Customer findById(int id);
    void remove(int id);

}
