import java.sql.*;

public class ConnEmp {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mits";
        String user = "root";
        String password = "Sushma@2006";

        try (Connection c = DriverManager.getConnection(url, user, password)) {

            System.out.println("Connection built successfully");

            Statement stmt = c.createStatement();

            // stmt.executeUpdate(
            //     "CREATE TABLE Employee (" +
            //     "empid INT PRIMARY KEY, " +
            //     "empname VARCHAR(50), " +
            //     "job_role VARCHAR(30), " +
            //     "hiredate DATE, " +
            //     "salary INT)"
            // );

            // System.out.println("Table created successfully!");

             stmt.executeUpdate(
                 "insert into Employee values(101, 'Sushma', 'Developer', '2026-06-19', 50000)"
             );

             stmt.executeUpdate(
                 "insert into Employee values (102, 'kamali', 'Tester', '2025-05-10', 40000)");

             stmt.executeUpdate("insert into Employee values (103, 'Anu', 'Manager', '2024-03-15', 70000)");
             

             stmt.executeUpdate("insert into Employee values (104, 'jyo', 'Analyst', '2023-01-20', 45000)");
            

             System.out.println(" Records inserted successfully!");

        ResultSet rs = stmt.executeQuery("select * from Employee");

System.out.println("Employee Records:");
System.out.println("enterId");


        } 
        catch (SQLException e) {
            e.printStackTrace();
        }
    }
}