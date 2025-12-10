public class HourlyFullTimeEmployee extends FullTimeEmployee {
    private double hours;
    private double hourlyRate;

    public HourlyFullTimeEmployee(String name, String address, String id, double hours, double hourlyRate, double benefitAmount) {
        super(name, address, id, benefitAmount);
        this.hours = hours;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculatePay() {
        return hours * hourlyRate;
    }

    @Override
    public String toFileString() {
        return "HOURLY_FULLTIME," + name + "," + address + "," + id + "," + hours + "," + hourlyRate + "," + benefitAmount;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Address: " + address;
    }
}
