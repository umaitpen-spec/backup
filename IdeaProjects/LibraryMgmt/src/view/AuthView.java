package view;
import java.util.Scanner;
import model.Member;
import service.AuthService;

public class AuthView {
    Scanner sc;
    AuthService authService = new AuthService();
    public AuthView(Scanner sc) {
            this.sc = sc;
    }

    public void SignUP() {
        boolean chk = true;
        String userName = "";
        String password = "";
        while(chk)
        {
            System.out.print("Enter Username");
            userName = sc.next();
            if(!"".equals(userName))
                chk = false;                
        }
        chk = true;
        while(chk)
        {
            System.out.print("Enter Password");
            password = sc.next();
            if(!"".equals(password))
                chk = false;                
        }
        authService.addUser(userName,password);

    }

    public Member login() {
        System.out.print("Enter Username");
        String userName = sc.next();
        System.out.print("Enter password");
        String password = sc.next();
        return authService.login(userName,password);
    }
    
}
