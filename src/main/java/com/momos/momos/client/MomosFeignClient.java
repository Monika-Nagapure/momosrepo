package com.momos.momos.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name="demo",url="${user.service.base-url}")
public interface MomosFeignClient {
    @GetMapping("/users/getall")
    List<String> getUsersByAlphabet();

    @GetMapping("/api/send-email/{email}")
    String getUserEmail(@PathVariable String email);
}





