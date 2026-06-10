package Encapsulation;

public class ElectronicsProduct {
    private int productID;
    private String name;
    private double price;

    public void applyDiscount(int disAmt)
    {
        this.price -= disAmt;
    }

    public double finalPrice()
    {
        return this.price;
    }
}
