# Vehicle Rental System

A simple Java console application for a vehicle rental system using Interface and Polymorphism.

## Exercise Requirements

The system allows the user to:

- Rent a Car based on the number of days.
- Rent a Bike based on the number of hours.
- Rent a Truck based on the number of weeks.
- Calculate the rental cost for each vehicle.
- View all rented vehicles.
- Store different vehicle types using `ArrayList<Vehicle>`.
- Use the `Vehicle` interface with:
    - `calculateRentalCost()`
    - `displayDetails()`

## Rental Rates

- Car: $50 per day
- Bike: $10 per hour
- Truck: $500 per week

## Extra Features

In addition to the exercise requirements, I added:

- A list of available Cars, Bikes, and Trucks.
- An option to view all available vehicles.
- The system checks if the requested vehicle is available before renting it.
- When a vehicle is rented, it is removed from the available vehicles list.
- The rented vehicle is added to the rented vehicles list.
- Display the total cost of all rented vehicles.

