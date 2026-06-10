package service;

import model.Buyer;
import model.User;
import model.UserType;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserService {
    List<User> userList = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    public UserService() {
    }

    public boolean login() {

        System.out.print("Enter UserName");
        String username = sc.next();
        System.out.print("Enter Password");
        String password = sc.next();
        User user = userList.stream()
                .filter(a->a.getUserName().equals(username)
                && a.getPassword().equals(password))
                .findFirst().orElse(null);
        if(user == null)
        {
            System.out.println("Login does not exit! Please register");
            registerUser();
        }
        else
        {
            System.out.println("Login Successfully!");
            return true;
        }
        return true;
    }

    public void registerUser()
    {
        System.out.print("Enter UserName");
        String username = sc.next();
        System.out.print("Enter Password");
        String password = sc.next();
        User user = userList.stream()
                .filter(a->a.getUserName().equals(username)
                        && a.getPassword().equals(password))
                .findFirst().orElse(null);
        if(user == null)
        {
            register(userList.size(), username,username,password,"","",UserType.BUYER);
            System.out.println("Login Now!");
            login();
        }
        else
        {
            System.out.println("User Already Exits!");
            login();
        }

    }
    public void register(int id, String name, String userName,
                         String password, String phoneNumber, String email, UserType userType) {

        User user = null;
        if (userType == UserType.BUYER) {
            user = new Buyer(
                    id,
                    name,
                    userName,
                    password,
                    phoneNumber,
                    email, userType);
        } else if (userType == UserType.SELLER) {
            user = new Buyer(
                    id,
                    name,
                    userName,
                    password,
                    phoneNumber,
                    email, userType);
        }
        User user1 = userList.stream()
                        .filter(a->a.getUserName().equals(userName))
                                .findFirst().orElse(null);
        if(user1 == null) {
            System.out.println("User Added Successfully!");
            userList.add(user);
        }
        else
        {
            System.out.println("User Exists Already!");

        }
    }

    public void logout() {
        System.exit(0);
    }

    public void createUser() {
        register(1, "Uma", "1234", "1234", "787228787",
                "uma@gmail.com", UserType.BUYER);
//        register(2, "Uma", "123", "123", "787228787",
//                "uma@gmail.com", UserType.BUYER);
//        register(3, "Uma", "123", "123", "787228787",
//                "uma@gmail.com", UserType.BUYER);
//        register(4, "Uma", "123", "123", "787228787",
//                "uma@gmail.com", UserType.BUYER);
//        register(5, "Uma", "123", "123", "787228787",
//                "uma@gmail.com", UserType.SELLER);
    }
}
