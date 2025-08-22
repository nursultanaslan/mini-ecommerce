package com.turkcell.service;

import com.turkcell.entity.Customer;
import com.turkcell.repository.IRepository;

import java.util.List;


public class CustomerService  {

    //Injection yapıldı.
    //Service sınıfları repository'leri D.Injection ile kullanır.
    IRepository<Customer> customerRepository;
    public CustomerService(IRepository<Customer> customerRepository) {
        this.customerRepository = customerRepository;
    }

    public void addCustomer(Customer customer){
        customerRepository.save(customer);
    }

    public Customer searchCustomerById(int id){
        Customer customer = customerRepository.getById(id);
        if(customer != null) {
            System.out.println("Kullanıcı mevcut.");
        }else {
            System.out.println("Kullanıcı bulunamadı.");
        }
        return customer;
    }

    public List<Customer> getAllCustomers(){
        System.out.println("Müşteri Listesi: ");
        List<Customer> customers = customerRepository.getAll();
        for (Customer customer: customers){
            System.out.println(
                    customer.getName() + "\n"+ customer.getEmail()+ "\n"+customer.getPhone() + "\n");
        }
        return customers;
    }
}