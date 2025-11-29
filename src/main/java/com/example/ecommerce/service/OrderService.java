package com.example.ecommerce.service;


import com.example.ecommerce.dto.CreateOrderRequest;
import com.example.ecommerce.dto.OrderCreated;
import com.example.ecommerce.dto.OrderItemDto;
import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.OrderItem;
import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class OrderService {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private OrderRepository orderRepo;

    public OrderCreated createOrder(CreateOrderRequest orderRequest){
        Order order =new Order();
        order.setStatus("PENDING");
        double totalItemsAmount=0;

        for(OrderItemDto item: orderRequest.getOrderItems()){
            OrderItem orderItem =new OrderItem();
            orderItem.setName(item.getName());
            orderItem.setPrice(item.getPrice());
            orderItem.setImage(item.getImage());
            orderItem.setQuantity(item.getQuantity());


            Product product = productRepo.findById(item.getProductId()).
                    orElseThrow(()->new RuntimeException("Product Not Found"));

            orderItem.setProduct(product);
            totalItemsAmount+=item.getPrice()*item.getQuantity();

            order.getOrderItems().add(orderItem);
        }
        order.setTotalItemsAmount(totalItemsAmount);
        double totalAmount=0;
        double taxAmount=10;

        totalAmount=totalItemsAmount+taxAmount;
        order.setTaxAmount(taxAmount);
        order.setTotalAmount(totalAmount);
        String refId=UUID.randomUUID().toString();
        order.setReferenceId(refId);
        orderRepo.save(order);
        return new OrderCreated(refId);
    }


    public Order getOrder(String referenceId){
        return orderRepo.findByReferenceId(referenceId).orElseThrow(()->
                new RuntimeException("No order Found with Ref Id"));
    }



}
