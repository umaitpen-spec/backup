package Encapsulation;

public class WashingMachine extends ElectronicsProduct {
    private int warrentyPeriodinMonths;

    public WashingMachine(int warrentyPeriodinMonths) {
        this.warrentyPeriodinMonths = warrentyPeriodinMonths;
    }

    public void extendWarrenty(int warrentyPeriodinMonths)
    {
        this.warrentyPeriodinMonths += warrentyPeriodinMonths;
    }
}
