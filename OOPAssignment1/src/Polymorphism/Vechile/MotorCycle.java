package Polymorphism.Vechile;

public class MotorCycle extends Vehicle {
    @Override
    public void startEngine() {
        System.out.println("Start the MotorCycle..");
    }

    @Override
    public void stopEngine() {
        System.out.println("Stop the MotorCycle..");
    }
}
