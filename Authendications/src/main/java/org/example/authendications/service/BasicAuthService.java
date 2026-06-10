package org.example.authendications.service;

import org.springframework.stereotype.Service;

@Service
public class BasicAuthService {
    public boolean validate(String userName,String password)
    {
        return userName.equals("admin@gmail.com") && password.equals("1234");
    }
}
