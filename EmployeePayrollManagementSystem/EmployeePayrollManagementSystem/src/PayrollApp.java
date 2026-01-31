import Dao.EmployeeDAO;
import Model.Employee;
import java.sql.Date;
import java.util.Scanner;

public class PayrollApp {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAO();

        while (true) {
            System.out.println("\n1.Add Employee\n2.View Employees\n3.Update Salary\n4.Delete Employee\n5.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Employee e = new Employee();
                    System.out.print("Name: ");
                    e.setEmpName(sc.next());
                    System.out.print("Department: ");
                    e.setDepartment(sc.next());
                    System.out.print("Salary: ");
                    e.setSalary(sc.nextDouble());
                    e.setJoinDate(new Date(System.currentTimeMillis()));
                    dao.addEmployee(e);
                    break;

                case 2:
                    dao.viewEmployees();
                    break;

                case 3:
                    System.out.print("Emp ID: ");
                    dao.updateSalary(sc.nextInt(), sc.nextDouble());
                    break;

                case 4:
                    System.out.print("Emp ID: ");
                    dao.deleteEmployee(sc.nextInt());
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}

