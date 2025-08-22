package com.turkcell.repository;

import com.turkcell.entity.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerRepository implements IRepository<Customer>{

    //In-Memory List
    List<Customer> customers = new ArrayList<>();

    @Override
    public void save(Customer customer) {
        customers.add(customer);
    }

    @Override
    public List<Customer> getAll() {
        return customers;
    }

    @Override
    public Customer getById(int id) {
        for (Customer customer : customers){
            if(customer.getId() == id){
                return customer;
            }
        }
        return null;
    }

}
