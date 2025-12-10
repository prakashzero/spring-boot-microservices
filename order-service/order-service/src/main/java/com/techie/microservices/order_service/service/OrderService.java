package com.techie.microservices.order_service.service;

import com.techie.microservices.order_service.client.InventoryClient;
import com.techie.microservices.order_service.dto.RequestOrder;
import com.techie.microservices.order_service.model.Order;
import com.techie.microservices.order_service.repository.OrderRepository;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
//@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final InventoryClient inventoryClient;

    public OrderService(OrderRepository orderRepository,InventoryClient inventoryClient){
        this.orderRepository=orderRepository;
        this.inventoryClient =inventoryClient;
    }
//    public InventoryClient(InventoryClient inventoryClient){this.inventoryClient=inventoryClient;}

    public void placeOrder(RequestOrder requestOrder){

        var isProductInstock=inventoryClient.isInStock(requestOrder.skuCode(),requestOrder.quantity());
        if(isProductInstock){
            //map the requestOrder to order obj
            Order order=new Order();
            order.setOrderNumber(UUID.randomUUID().toString());
            order.setPrice(requestOrder.price());
            order.setSkuCode(requestOrder.skuCode());
            order.setQuantity(requestOrder.quantity());
            //save to db
            orderRepository.save(order);
        }
        else {
            throw new RuntimeException("Product with SkuCode "+requestOrder.skuCode()+" is not in stock");
        }



    }

}
