package com.valkyrie.api_gateway.model;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;

@Configuration
public class Api {
    private String initialRoute(String host, int number) {return String.format("http://%s:%d/", host, number);}

    private String initialRoute(int number) {return String.format("http://localhost:%d/", number);}

    private RouterFunction<ServerResponse> post(String name, String finalRoute, String initialRoute) {
        return route(name).POST(finalRoute, http()).before(uri(initialRoute)).build();
    }

    private RouterFunction<ServerResponse> get(String name, String finalRoute, String initialRoute) {
        return route(name).GET(finalRoute, http()).before(uri(initialRoute)).build();
    }

    private RouterFunction<ServerResponse> delete(String name, String finalRoute, String initialRoute) {
        return route(name).DELETE(finalRoute, http()).before(uri(initialRoute)).build();
    }

    @Bean
    public RouterFunction<ServerResponse> routerFunction() {
        return post("authentication", "/user/**", initialRoute(8085))
                .and(
                        post("cart-post", "/cart/**", initialRoute(8084))
                ).and(
                        get("cart-get", "/cart/**", initialRoute(8084))
                ).and(
                        delete("cart-delete", "/cart/**", initialRoute(8084))
                ).and(
                        post("order-post", "/order/**", initialRoute(8083))
                ).and(
                        get("order-get", "/order/**", initialRoute(8083))
                ).and(
                        delete("order-delete", "/order/**", initialRoute(8083))
                ).and(
                        post("product-post", "/product/**", initialRoute(8082))
                ).and(
                        get("product-get", "/product/**", initialRoute(8082))
                ).and(
                        delete("product-delete", "/product/**", initialRoute(8082))
                ).and(
                        post("seller-post", "/seller/**", initialRoute(8081))
                ).and(
                        get("seller-get", "/seller/**", initialRoute(8081))
                ).and(
                        delete("seller-delete", "/seller/**", initialRoute(8081))
                );
    }
}
