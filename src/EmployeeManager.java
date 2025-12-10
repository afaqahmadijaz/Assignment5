import java.io.*;
import java.util.ArrayList;

public class EmployeeManager {
    private ArrayList<Employee> employees;

    public EmployeeManager() {
        employees = new ArrayList<>();
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void deleteEmployee(String id) {
        employees.removeIf(emp -> emp.getId().equals(id));
    }

    public void reportAllEmployees() {
        for (Employee emp : employees) {
            System.out.println(emp);
        }
    }

    public void reportByType(Class<?> type) {
        for (Employee emp : employees) {
            if (type.isInstance(emp)) {
                System.out.println(emp);
            }
        }
    }

    public void reportAboveAmount(double amount) {
        for (Employee emp : employees) {
            if (emp.calculatePay() > amount) {
                System.out.println(emp + ", Pay: " + emp.calculatePay());
            }
        }
    }

    public void saveToFile(String filename) throws IOException {
        PrintWriter writer = new PrintWriter(new FileWriter(filename));
        for (Employee emp : employees) {
            writer.println(emp.toFileString());
        }
        writer.close();
    }

    public void loadFromFile(String filename) throws IOException {
        employees.clear();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            String type = parts[0];

            if (type.equals("SALARIED")) {
                employees.add(new SalariedEmployee(parts[1], parts[2], parts[3],
                        Double.parseDouble(parts[4]), Double.parseDouble(parts[5])));
            } else if (type.equals("HOURLY_FULLTIME")) {
                employees.add(new HourlyFullTimeEmployee(parts[1], parts[2], parts[3],
                        Double.parseDouble(parts[4]), Double.parseDouble(parts[5]), Double.parseDouble(parts[6])));
            } else if (type.equals("PARTTIME")) {
                employees.add(new PartTimeEmployee(parts[1], parts[2], parts[3],
                        Double.parseDouble(parts[4]), Double.parseDouble(parts[5])));
            }
        }
        reader.close();
    }
}
