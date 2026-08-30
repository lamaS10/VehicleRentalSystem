public class Car implements Vehicle{
    private String model;
    private int days;

    public Car() {}

    public Car(String model) {
        this.model = model;
    }

    public Car(String model, int days) {
        this.model = model;
        this.days = days;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    @Override
    public double calculateRentalCost() {
        double cost = days * 50;
        return cost;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car model: " + model);
        System.out.println("Rental days: " + days);
    }
}
