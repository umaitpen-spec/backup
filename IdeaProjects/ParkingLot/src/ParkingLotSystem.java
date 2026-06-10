import model.*;
import service.ParkingService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static service.ParkingService.*;

public class ParkingLotSystem {
    static Scanner sc = new Scanner(System.in);

    static void main() {
        ParkingService parkingService = new ParkingService();
        System.out.println("Welcome To Parking System!");
        List<ParkingFloor> floorList = parkingService.initalizeSystem();
        while(true)
        {
            System.out.println("Enter the Options");
            System.out.println("1.Display available Space");
            System.out.println("2.Park Vechile");
            System.out.println("3.UnPark Vechile");
            System.out.println("4.Exit");
            int choice = sc.nextInt();
            switch (choice)
            {
                case 1:
                    parkingService.displaySpaces();
                    break;
                case 2:
                    parkingService.parkVechile();
                    break;
                case 3:
                    parkingService.unParkVechile();
                    break;
                default:
                    System.exit(0);
            }
        }

    }
}
Remove Outermost Parentheses
Reverse words in a given string / Palindrome Check
Largest Odd Number in a String
Longest Common Prefix
Isomorphic String