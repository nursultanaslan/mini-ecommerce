package com.turkcell;

import com.turkcell.entity.Customer;
import com.turkcell.entity.OrderItem;
import com.turkcell.entity.Product;
import com.turkcell.repository.CustomerRepository;
import com.turkcell.repository.OrderRepository;
import com.turkcell.repository.ProductRepository;
import com.turkcell.service.CustomerService;
import com.turkcell.service.OrderService;
import com.turkcell.service.ProductService;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //CustomerService ile müşteri ekle.
        CustomerService customerService = new CustomerService(new CustomerRepository());
        Customer customer = new Customer();
        customer.setId(1);
        customer.setName("Nur");
        customer.setEmail("nur@gmail.com");
        customer.setPhone("05354638074");
        customerService.addCustomer(customer);

        //ProductService ile ürün ekle.
        ProductService productService = new ProductService(new ProductRepository());

        Product product= new Product();
        product.setId(1);
        product.setName("Laptop");
        product.setPrice(25000.00);
        product.setStock(10);

        productService.addProduct(product);

        Product product2 = new Product();
        product2.setId(2);
        product2.setName("Masa Lambası");
        product2.setPrice(300.00);
        product2.setStock(5);

        productService.addProduct(product2);

        //Tüm ürünleri listele.
        List<Product> products = productService.getAllProducts();
        System.out.println("Ürün Listesi: ");
        for (Product product1 : products){
            System.out.println("Id:" + product1.getId() +
                    "\nName: " + product1.getName()+
                    "\nPrice: " + product1.getPrice()+
                    "\nStock: " + product1.getStock());
        }
        System.out.println("******\n");

        //createOrder() methodu için OrderItem Listesi oluştur.
        List<OrderItem> items = new ArrayList<>();

        OrderItem item1 = new OrderItem();
        item1.setProductId(product.getId());
        item1.setQuantity(4);
        items.add(item1);


        OrderItem item2 = new OrderItem();
        item2.setProductId(product2.getId());
        item2.setQuantity(2);
        items.add(item2);

        //OrderService ile müşteri için ürün siparişi oluştur.
        OrderService orderService = new OrderService(new OrderRepository(), productService, customerService);

        orderService.createOrder(1, items);



    }
}