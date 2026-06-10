package service;

import model.Member;
import repo.UserRepo;

public class AuthService {
    UserRepo userRepo;
    public AuthService()
    {
        userRepo = new UserRepo();   
    }
    public void addUser(String userName, String password) {
        userRepo.addUser(userName, password);
    }
    public Member login(String userName, String password) {
        return userRepo.login(userName, password);
    }
}
