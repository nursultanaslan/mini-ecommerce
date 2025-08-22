package com.turkcell.service;

import com.turkcell.entity.Customer;
import com.turkcell.entity.Order;
import com.turkcell.entity.OrderItem;
import com.turkcell.entity.Product;
import com.turkcell.repository.IRepository;

import java.util.List;

public class OrderService {

    //Injection
    private final IRepository<Order> orderRepository;
    private final ProductService productService;
    private final CustomerService customerService;

    public OrderService(IRepository<Order> orderRepository, ProductService productService, CustomerService customerService){
        this.orderRepository = orderRepository;
        this.productService = productService;
        this.customerService = customerService;
    }

    public List<Order> getAllOrders(){
        return orderRepository.getAll();
    }


    public void createOrder(int customerId, List<OrderItem> items){
        double totalPrice = 0.0;

        Customer customer = customerService.searchCustomerById(customerId);
        if(customer == null){
            System.out.println("Sipariş oluşturulamaz. Kullanıcı bulunamadı.");
            return;
        }

        for (OrderItem item: items){
            //ürünü getir.
            Product product = productService.getProductById(item.getProductId());
            //stogunu kontrol et.
            if(!productService.checkStock(item.getProductId(), item.getQuantity())){
                System.out.println(product.getName() +"ürünün stoğu yeterli değil. Sipariş oluşturulamadı.");
                return;
            }

            //stoktan düs
            product.setStock(product.getStock() - item.getQuantity());

            //ürünün fiyatını hesapla
            item.setPrice(product.getPrice() * item.getQuantity());

            //totalPrice'a ekle.
            totalPrice += item.getPrice();
        }

        Order order = new Order();
        order.setCustomerId(customerId);
        order.setItems(items);
        order.setTotalPrice(totalPrice);

        orderRepository.save(order);
        System.out.println("Sipariş oluşturuldu. Toplam sipariş tutarı: " + totalPrice);
    }
}