package com.valkyrie.api_gateway.config;

import com.valkyrie.api_gateway.feign.AuthenticationFeignController;
import com.valkyrie.api_gateway.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class CustomUserDetailsService implements UserDetailsService {
    private AuthenticationFeignController authFeign;
    @Autowired
    private void setAuthFeign(AuthenticationFeignController authFeign) {this.authFeign = authFeign;}

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        ResponseEntity<User> response = authFeign.findUser(username);

        if (response == null || response.getBody() == null) {
            throw new UsernameNotFoundException("USER-404");
        }

        return CustomUserDetails.initialize(response.getBody());
    }
}
