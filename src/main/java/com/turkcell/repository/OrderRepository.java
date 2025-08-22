package com.turkcell.repository;

import com.turkcell.entity.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderRepository implements IRepository<Order>{

    //In-Memory List
    List<Order> orders = new ArrayList<>();

    @Override
    public void save(Order order){
        orders.add(order);
    }

    @Override
    public List<Order> getAll() {
        return orders;
    }

    @Override
    public Order getById(int id) {
        return null;
    }


}
