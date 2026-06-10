package repo;

import java.util.HashMap;
import java.util.Map;
import model.Member;

public class UserRepo {
    public static Map<String,Member> userRepo = new HashMap<>();
    public static Map<String,String> bookRepo = new HashMap<>();

    public void addUser(String userName,String password)
    {
        if(userRepo.containsKey(userName))
        {
            System.out.println("User Already Exists");            
        }
        else
        {
            userRepo.put(userName,new Member(userName,password));
            System.out.println("User Registered");  
        }
    }
    public Member login(String userName,String password)
    {
         if(userRepo.containsKey(userName))
        {
            System.out.println("Logged In");
            return userRepo.get(userName);
        }
        else
        {
            System.out.println("User does not exists");
            return null;
        }
    }
}
