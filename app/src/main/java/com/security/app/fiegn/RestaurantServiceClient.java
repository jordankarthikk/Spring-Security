package com.security.app.fiegn;


import com.security.app.dto.OrderResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "RESTAURANT-SERVICE")
public interface RestaurantServiceClient {

    @GetMapping("/restaurant/orders/status/{orderId}")
    OrderResponseDTO fetchOrderStatus(@PathVariable("orderId") String orderId);
}
