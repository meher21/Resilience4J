package com.spring.circuit_breaaker.catalog_service.controller;

import com.spring.circuit_breaaker.catalog_service.entity.Order;
import com.spring.circuit_breaaker.catalog_service.repository.OrderRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/category-service")
public class CategoryController {


    @Autowired
    OrderRepository orderRepository;


    @PostMapping("/addOrder")
    public ResponseEntity<?> addOrder(@RequestBody Order order){
        orderRepository.save(order);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/getAllOrders")
    public List<Order> fetchAllOrders(){
        return orderRepository.findAll();
    }

    @GetMapping("/getOrderByCatergory/{category}")
    public List<Order> getOrderByCategory(@PathVariable String category){
        return orderRepository.findOrdersByCategory(category);
    }
}
