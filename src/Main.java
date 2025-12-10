/* A company XYZ has two types of employees: full time employees and part-time employees.
The full time employees can be salaried employees or can be hourly employees.
The hourly full time employees and the part-time employees has number of hours they can work and hourly rate.

Here is the information for all employees:

- full time employee has benefit amount
- Salaried full time employees: name, address, id, salary
- Hourly full time employees: name, address, id, hours, hourly rate
- Part-time employees: name, address, id, hours, hourly rate

Write a program that will allow XYZ company to do the following:

- Add a new employee
- Delete an employee
- Report all the employees or report a special type of employees
- Report all employees that make above certain amount of money
- Save all current employees to a file
- Upload employees from a file */

import java.io.IOException;

public class Main {
    public static void main(String[] args) {

        EmployeeManager manager = new EmployeeManager();

        manager.addEmployee(new SalariedEmployee("Alla Ddin", "123 Agrabah St", "E001", 800000000, 999999999));
        manager.addEmployee(new HourlyFullTimeEmployee("Bat Man", "456 Wayne Tower Ave", "E002", 720, 259999999, 300000000));
        manager.addEmployee(new PartTimeEmployee("Super Man", "526 Superior Ave", "E003", 20, 7.25));

        System.out.println("All Employees:");
        manager.reportAllEmployees();

        System.out.println("\nSalaried Employees:");
        manager.reportByType(SalariedEmployee.class);

        System.out.println("\nEmployees making above $50000:");
        manager.reportAboveAmount(50000);

        // Save to file
        try {
            manager.saveToFile("employees.txt");
            System.out.println("\nSaved to file");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Delete employee
        //manager.deleteEmployee("E001");

        // Load from file
        try {
            manager.loadFromFile("employees.txt");
            System.out.println("\nLoaded from file");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}