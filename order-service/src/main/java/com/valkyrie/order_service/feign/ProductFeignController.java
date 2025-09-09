package com.valkyrie.order_service.feign;

import org.springframework.cloud.openfeign.FeignClient;

@FeignClient("PRODUCT-SERVICE")
public interface ProductFeignController {
}
