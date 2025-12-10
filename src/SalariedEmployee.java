public class SalariedEmployee extends FullTimeEmployee{
    private double salary;

    public SalariedEmployee(String name, String address, String id, double salary, double benefitAmount) {
        super(name, address, id, benefitAmount);
        this.salary = salary;
    }

    @Override
    public double calculatePay() {
        return salary;
    }

    @Override
    public String toFileString() {
        return "SALARIED," + name + "," + address + "," + id + "," + salary + "," + benefitAmount;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Address: " + address;
    }
}
