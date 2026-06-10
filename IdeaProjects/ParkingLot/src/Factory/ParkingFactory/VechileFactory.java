package Factory.ParkingFactory;

import model.Bike;
import model.Car;
import model.Vechile;

import java.util.Scanner;

public class VechileFactory {
    Scanner sc  = new Scanner(System.in);
    public Vechile createVechile(int choice)
    {
        Vechile v = null;
        System.out.println("Enter Vechile Number");
        String num = sc.next();
        switch (choice)
        {
            case 1:
                v = new Car(num);
                break;
            case 2:
                v = new Bike(num);
                break;
            case 3:
                v = new Car(num);
                break;
        }
        return Vechile;
    }
}
