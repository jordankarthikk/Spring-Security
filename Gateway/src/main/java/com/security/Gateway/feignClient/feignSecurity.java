package com.security.Gateway.feignClient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "IDENTITY-SERVICE")
public interface feignSecurity {

    @GetMapping("/auth/validate")
    String validateToken(@RequestParam("token") String token);

}
