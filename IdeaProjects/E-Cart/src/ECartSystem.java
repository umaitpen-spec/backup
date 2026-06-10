import service.OrderService;
import service.UserService;

import java.util.Scanner;
import java.util.SequencedCollection;

public class ECartSystem {
    public static void main(String[] args) {
        UserService uService = new UserService();
        Scanner sc= new Scanner(System.in);
        //OrderService orderService = new OrderService(1);
        uService.createUser();
        boolean status = uService.login();
        if(status)
        {
            while(true)
            {
                displayChoices();
                int choice = sc.nextInt();
                switch (choice)
                {
                    case 1:
                        addItemToCart();
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        System.exit(0);
                    default:
                        System.exit(0);
                }

            }
        }
    }
    static void displayChoices()
    {
        System.out.println("Select the choices:");
        System.out.println("1.Add Item to Cart");
        System.out.println("2.Delete Item to Cart");
        System.out.println("3.Update Item to Cart");
        System.out.println("4.Display available item Cart");
        System.out.println("5.Exit");
    }
}
