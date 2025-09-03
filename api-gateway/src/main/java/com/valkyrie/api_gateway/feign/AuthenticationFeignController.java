package com.valkyrie.api_gateway.feign;

import com.valkyrie.api_gateway.model.AuthenticationByPass;
import com.valkyrie.api_gateway.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(value = "AUTHENTICATION-SERVICE", configuration = AuthenticationByPass.class)
public interface AuthenticationFeignController {

    @GetMapping("/user/find-user")
    ResponseEntity<User> findUser(@RequestParam String username);
}
