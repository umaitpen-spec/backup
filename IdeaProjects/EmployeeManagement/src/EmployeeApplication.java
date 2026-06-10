import models.Employee;
import models.FullTimeEmployee;
import models.PartTimeEmployee;
import service.employeeManager;

import java.sql.SQLException;

public class EmployeeApplication {
    public static void main(String[] args) {
        try
        {
            Employee fEmp = new FullTimeEmployee(1,"Rahul",80000);
            Employee pEmp = new PartTimeEmployee(2,"Purusothaman",16,2000);
            fEmp.display();
            pEmp.display();
            employeeManager emp = new employeeManager();
            emp.addEmployee(2,"Purusothaman",95000.00);
        }
        catch (Exception ex)
        {
            System.out.println("Error!"+ ex);
        }

    }
}
