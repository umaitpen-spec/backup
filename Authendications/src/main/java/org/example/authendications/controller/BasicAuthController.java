package org.example.authendications.controller;

import org.example.authendications.service.BasicAuthService;
import org.example.authendications.util.Base64Util;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Basic")
public class BasicAuthController {

    @Autowired
    private BasicAuthService basicAuthService;

    @PostMapping("/login")
    public String login(@RequestHeader("Authorization") String authHeader) {

        // Remove "Basic " Authorization


        String base64Credentials = authHeader.substring(6);
        System.out.println(authHeader);
        // Decode
        String decoded = Base64Util.decode(base64Credentials);
        System.out.println("Login API hit");
        String[] values = decoded.split(":");
        String username = values[0];
        String password = values[1];

        System.out.println(username + password);
        System.out.println("Login API hit");

        if (basicAuthService.validate(username, password)) {
            return "Basic64 Authendication Success ✅";
        } else {
            return "Invalid Credentials ❌";
        }
        //return "Basic Auth Success ✅";
    }
}
