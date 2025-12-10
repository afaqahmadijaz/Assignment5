public abstract class FullTimeEmployee extends Employee {
        protected double benefitAmount;

    public FullTimeEmployee(String name, String address, String id, double benefitAmount) {
            super(name, address, id);
            this.benefitAmount = benefitAmount;
        }
}
