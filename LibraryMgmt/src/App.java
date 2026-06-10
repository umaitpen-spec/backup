import java.util.Scanner;
import model.Library;
import model.Member;
import view.AuthView;
import view.BookView;

public class App {
    
    public static void main(String[] args) throws Exception {
        System.out.println("Welcome to Library Management System!");
        Scanner sc = new Scanner(System.in);
        Library lib = new Library();
        Member currUser = null;
        AuthView authView = new AuthView(sc);
        BookView bookView = new BookView(sc);
        while(true)
        {
            System.out.println("Select The Option:");
            System.out.println("1.SignUP to Register");
            System.out.println("2.Login");
            System.out.println("3.Borrow Book");
            System.out.println("4.Return Book");
            int Choice = sc.nextInt();
            switch (Choice) {
                case 1:
                    authView.SignUP();
                    break;
                case 2:
                    currUser = authView.login();
                    break;
                case 3:
                    bookView.borrowBook(currUser);
                    break;
                case 4:
                    bookView.returnBook(currUser);
                    break;
                default:
                    System.exit(0);
            }
        }
    }
}
