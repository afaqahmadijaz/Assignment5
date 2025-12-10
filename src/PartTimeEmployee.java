public class PartTimeEmployee extends Employee {
    private double hours;
    private double hourlyRate;

    public PartTimeEmployee(String name, String address, String id, double hours, double hourlyRate) {
        super(name, address, id);
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatePay() {
        return hours * hourlyRate;
    }

    @Override
    public String toFileString() {
        return "PARTTIME," + name + "," + address + "," + id + "," + hours + "," + hourlyRate;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Address: " + address;
    }
}
