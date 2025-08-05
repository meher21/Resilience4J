package com.spring.circuit_breaaker.user_service.controller;

import com.spring.circuit_breaaker.user_service.dto.OrderDTO;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RestController
@RequestMapping("/user-service")
public class UserController {

    @Autowired
    @Lazy
    RestTemplate restTemplate;
    private static final String USER_SERVICE="userService";
    private static final String url="http://localhost:9191/category-service";
    @GetMapping("/getOrderUsingCategory/{category}")
    @CircuitBreaker(name = USER_SERVICE,fallbackMethod = "getAllAvailableProducts")
    public List<OrderDTO> getOrderUsingCategory(@PathVariable String category){
       return restTemplate().getForObject(url+"/getOrderByCatergory"+"/"+category, ArrayList.class);
    }

    public List<OrderDTO> getAllAvailableProducts(Exception e){
        return Stream.of(new OrderDTO(1,"pc","electronics","grey",200000)).collect(Collectors.toList());
    }
    @Bean
    public RestTemplate restTemplate(){
        return new RestTemplate();
    }
}
