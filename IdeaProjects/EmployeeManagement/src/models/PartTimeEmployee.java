package models;

public class PartTimeEmployee extends Employee{
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(int id, String name,int hoursWorked, double hourlyRate) {
        super(id, name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary()
    {
        return hourlyRate*hoursWorked;
    }

    @Override
    public void display()
    {
        super.display();
        System.out.println("Salary:"+calculateSalary());
    }
}
