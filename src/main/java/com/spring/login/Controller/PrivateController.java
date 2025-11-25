package com.spring.login.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PrivateController {
    @GetMapping("/private/secret")
    public String login() {
        return "This requires login to see";
    }
}
