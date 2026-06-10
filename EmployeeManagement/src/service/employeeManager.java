package service;

import util.DBConnection;

import java.sql.*;
import java.time.LocalDate;

public class employeeManager {
    Connection connection;
    public employeeManager()
    {
        try {
            this.connection = DBConnection.getConnect();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void addEmployee(int id,String name,double salary)
    {
        try {
            PreparedStatement stmt = connection.prepareStatement(
                    "insert into Employee values(?,?,?,?,?);");
            stmt.setInt(1, id);
            stmt.setString(2, name);
            stmt.setDouble(3, salary);
            stmt.setDate(4, Date.valueOf(LocalDate.now()));
            stmt.setDate(5, Date.valueOf(LocalDate.now()));
            System.out.println("Data inserted1");
            int res = stmt.executeUpdate();

            System.out.println(res);
        }
        catch (SQLException ex)
        {
            System.out.println("errror" + ex);
        }
    }
    public void updateEmployee()
    {

    }
}
