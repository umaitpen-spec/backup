package org.example.authendications.service;

import org.example.authendications.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JWTAuthService {


    public boolean validate(String userName,String password)
    {
        if(userName.equals("admin@gmail.com") && password.equals("1234"))
            return true;
           // String token =  JwtUtil.generateToken(userName);
        return false;
    }
}
