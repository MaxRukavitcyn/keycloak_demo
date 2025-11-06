package com.example.keycloak.demo_keycloak.controller;

import com.example.keycloak.demo_keycloak.model.TUser;
import com.example.keycloak.demo_keycloak.reposytory.TUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
public class TestController {

    @Autowired
    private TUserRepository userRepository;

    @GetMapping("/token")
    public String getMessage(Principal principal) {
        OAuth2User principal1 = ((OAuth2AuthenticationToken) principal).getPrincipal();
        String login = principal1.getAttribute("preferred_username");
        if (login != null) {
            TUser user = userRepository.findByLogin(login);
            if (user != null) {
                return user.getLogin();
            }
        }

        return "";
    }
}
