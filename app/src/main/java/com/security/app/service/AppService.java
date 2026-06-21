package com.security.app.service;

import com.security.app.dto.OrderResponseDTO;
import com.security.app.fiegn.RestaurantServiceClient;
import org.springframework.beans.factory.annotation.Autowired;

public class AppService {
    @Autowired
    private RestaurantServiceClient restaurantServiceClient;

    public String greeting() {
        return "Welcome to Swiggy App Service";
    }

    public OrderResponseDTO checkOrderStatus(String orderId) {
        return restaurantServiceClient.fetchOrderStatus(orderId);
    }
}
