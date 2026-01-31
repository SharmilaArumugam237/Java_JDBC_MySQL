package Dao;

import DB.DBConnection;
import Model.Employee;
import java.sql.*;

public class EmployeeDAO {

    // CREATE
    public void addEmployee(Employee emp) throws Exception {
        String sql = "INSERT INTO employee (emp_name, department, salary, join_date) VALUES (?, ?, ?, ?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, emp.getEmpName());
        ps.setString(2, emp.getDepartment());
        ps.setDouble(3, emp.getSalary());
        ps.setDate(4, emp.getJoinDate());

        ps.executeUpdate();
        System.out.println("Employee added successfully");
    }

    // READ
    public void viewEmployees() throws Exception {
        String sql = "SELECT * FROM employee";
        Connection con = DBConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println(
                    rs.getInt("emp_id") + " | " +
                            rs.getString("emp_name") + " | " +
                            rs.getString("department") + " | " +
                            rs.getDouble("salary") + " | " +
                            rs.getDate("join_date")
            );
        }
    }

    // UPDATE
    public void updateSalary(int empId, double salary) throws Exception {
        String sql = "UPDATE employee SET salary=? WHERE emp_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setDouble(1, salary);
        ps.setInt(2, empId);

        ps.executeUpdate();
        System.out.println("Salary updated");
    }

    // DELETE
    public void deleteEmployee(int empId) throws Exception {
        String sql = "DELETE FROM employee WHERE emp_id=?";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, empId);
        ps.executeUpdate();
        System.out.println("Employee deleted");
    }
}
