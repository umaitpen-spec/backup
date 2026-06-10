package Polymorphism.Vechile;

public class Car extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Start the Car..");
    }

    @Override
    public void stopEngine() {
        System.out.println("Stop the Car..");
    }

    @Override
    public void drive()
    {
        System.out.println("Repairing a Car");
    }
}
