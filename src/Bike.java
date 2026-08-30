public class Bike implements Vehicle{
    private String brand;
    private int hour;
    public Bike() {
    }

    public Bike(String brand) {
        this.brand = brand;
    }

    public Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getHour() {
        return hour;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

    @Override
    public double calculateRentalCost() {
        double cost = hour * 10;
        return cost;
    }

    @Override
    public void displayDetails() {
        System.out.println("Bike brand: " + brand);
        System.out.println("Rental hours: " + hour);
    }
}
