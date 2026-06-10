package service;

import model.ParkingFloor;
import model.ParkingSpot;
import model.VechileType;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ParkingService {
    Scanner sc = new Scanner(System.in);
    public void unParkVechile() {
    }

    public void parkVechile() {
        System.out.println("Enter the Vechile Type");
        System.out.println("1.CAR");
        System.out.println("2.BIKE");
        System.out.println("3.TRUCK");
        int choice = sc.nextInt();
        System.out.println("Enter the vechile registration Number:");
        String rNum = sc.next();

    }

    public void displaySpaces() {
    }

    public List<ParkingFloor> initalizeSystem() {
        List<ParkingFloor> floorList = new ArrayList<>();
        for (int i = 1; i <= 3; i++) {
            ParkingFloor floor = new ParkingFloor(1);
            for (int j = 1; j <= 5;j++) {
                ParkingSpot spot = null;
                if(i == 1)
                    spot = new ParkingSpot(floor, i, VechileType.CAR);
                if(i == 2)
                    spot = new ParkingSpot(floor, i, VechileType.BIKE);
                if(i == 3)
                    spot = new ParkingSpot(floor, i, VechileType.TRUCK);
                floor.getSpotList().add(spot);
            }
            floorList.add(floor);
        }
    }
}
