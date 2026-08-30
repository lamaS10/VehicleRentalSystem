import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //available car
        ArrayList<Car> availableCars = new ArrayList<>();
        availableCars.add(new Car("Toyota Camry"));
        availableCars.add(new Car("Hyundai Sonata"));
        availableCars.add(new Car("Honda Accord"));

        //available bike
        ArrayList<Bike> availableBikes = new ArrayList<>();
        availableBikes.add(new Bike("Yamaha"));
        availableBikes.add(new Bike("Honda"));
        availableBikes.add(new Bike("Suzuki"));

        //available truck
        ArrayList<Truck> availableTrucks = new ArrayList<>();
        availableTrucks.add(new Truck("Pickup Truck"));
        availableTrucks.add(new Truck("Box Truck"));
        availableTrucks.add(new Truck("Flatbed Truck"));

        //all rented vehicles
        ArrayList<Vehicle> rentedVehicles = new ArrayList<>();


        int choice;

        do {
            //print menu
            System.out.println("\n Vehicle Rental System \n");
            System.out.println("1. View Available Vehicles");
            System.out.println("2. Rent a Car");
            System.out.println("3. Rent a Bike");
            System.out.println("4. Rent a Truck");
            System.out.println("5. View Rented Vehicles");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                //view available vehicles
                case 1:
                    System.out.println("\n Available Vehicles \n");

                    System.out.println("\nCars:");
                    if (availableCars.isEmpty()) {
                        System.out.println("No cars available.");
                    } else {
                        for (Car car : availableCars) {
                            System.out.println("- " + car.getModel());
                        }
                    }
                    System.out.println("\n-------------------\n");


                    System.out.println("\nBikes:");
                    if (availableBikes.isEmpty()) {
                        System.out.println("No bikes available.");
                    } else {
                        for (Bike bike : availableBikes) {
                            System.out.println("- " + bike.getBrand());
                        }
                    }

                    System.out.println("\n-------------------\n");
                    System.out.println("\nTrucks:");
                    if (availableTrucks.isEmpty()) {
                        System.out.println("No trucks available.");
                    } else {
                        for (Truck truck : availableTrucks) {
                            System.out.println("- " + truck.getType());
                        }
                    }
                    System.out.println("\n-------------------\n");
                    break;
                //rent car
                case 2:
                    System.out.println("\n Rent a Car \n");

                    if (availableCars.isEmpty()) {
                        System.out.println("Sorry, there are no cars available.");
                        break;
                    }

                    System.out.print("Enter car model: ");
                    String carModel = input.nextLine();

                    Car selectedCar = null;

                    for (Car car : availableCars) {
                        if (car.getModel().equalsIgnoreCase(carModel)) {
                            selectedCar = car;
                            break;
                        }
                    }

                    if (selectedCar != null) {

                        System.out.println("The car is available!");

                        System.out.print("How many days do you want to rent it: ");
                        int days = input.nextInt();

                        selectedCar.setDays(days);
                        rentedVehicles.add(selectedCar);
                        availableCars.remove(selectedCar);

                        System.out.println("Car rented successfully!");
                        System.out.println("Rental cost: $" + selectedCar.calculateRentalCost());
                    } else {
                        System.out.println("Sorry, this car is not available.");
                    }
                    System.out.println("\n-------------------\n");
                    break;
                //rent bike
                case 3:
                    System.out.println("\n Rent a Bike \n");

                    if (availableBikes.isEmpty()) {
                        System.out.println("Sorry, there are no bikes available.");
                        break;
                    }

                    System.out.print("Enter bike brand: ");
                    String bikeBrand = input.nextLine();

                    Bike selectedBike = null;
                    for (Bike bike : availableBikes) {
                        if (bike.getBrand().equalsIgnoreCase(bikeBrand)) {
                            selectedBike = bike;
                            break;
                        }
                    }

                    if (selectedBike != null) {

                        System.out.println("The bike is available!");

                        System.out.print("How many hours do you want to rent it: ");
                        int hours = input.nextInt();

                        selectedBike.setHour(hours);

                        rentedVehicles.add(selectedBike);
                        availableBikes.remove(selectedBike);

                        System.out.println("Bike rented successfully!");
                        System.out.println("Rental cost: $" + selectedBike.calculateRentalCost());

                    } else {
                        System.out.println("Sorry, this bike is not available.");
                    }
                    System.out.println("\n-------------------\n");
                    break;
                //rent truck
                case 4:
                    System.out.println("\n Rent a Truck \n");

                    if (availableTrucks.isEmpty()) {
                        System.out.println("Sorry, there are no trucks available.");
                        break;
                    }

                    System.out.print("Enter truck type: ");
                    String truckType = input.nextLine();

                    Truck selectedTruck = null;

                    for (Truck truck : availableTrucks) {
                        if (truck.getType().equalsIgnoreCase(truckType)) {
                            selectedTruck = truck;
                            break;
                        }
                    }

                    if (selectedTruck != null) {

                        System.out.println("The truck is available!");

                        System.out.print("How many weeks do you want to rent it: ");
                        int weeks = input.nextInt();

                        selectedTruck.setWeek(weeks);

                        rentedVehicles.add(selectedTruck);
                        availableTrucks.remove(selectedTruck);

                        System.out.println("Truck rented successfully!");
                        System.out.println("Rental cost: $" + selectedTruck.calculateRentalCost());

                    } else {
                        System.out.println("Sorry, this truck is not available.");
                    }
                    System.out.println("\n-------------------\n");
                    break;
                //view rented vehicles
                case 5:
                    System.out.println("\n Rented Vehicles \n");

                    if (rentedVehicles.isEmpty()) {
                        System.out.println("There are no rented vehicles.");
                    } else {
                        double totalCost = 0;

                        for (Vehicle vehicle : rentedVehicles) {
                            vehicle.displayDetails();
                            System.out.println("Rental cost: $"+vehicle.calculateRentalCost());
                            totalCost += vehicle.calculateRentalCost();
                            System.out.println("----------------------");
                        }
                        System.out.println("Total rental cost: $" + totalCost);
                    }
                    System.out.println("\n-------------------\n");
                    break;
                case 6:
                    System.out.println("\nThank you for using Vehicle Rental System!");
                    break;
                default:
                    System.out.println("Invalid choice, please try again.");
            }

        } while (choice != 6);

    }
}