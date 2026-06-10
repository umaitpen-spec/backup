package Inheritance.Employee;

public abstract  class Employee {
    private String name;
    private String address;
    private double salary;
    private String jobTitle;

    public abstract double calculateBonus();
    public abstract void generatePerformanceReport();

}
