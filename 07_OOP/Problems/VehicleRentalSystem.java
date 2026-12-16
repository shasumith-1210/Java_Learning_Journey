// Topic - 4 : Vehicle Rental System

/*
 * VEHICLE RENTAL SYSTEM
 *
 * This program uses an abstract parent class and overriding
 * to calculate rental charges for different vehicle types.
 */

abstract class RentalVehicle {
    String registrationNumber;
    double dailyRate;

    RentalVehicle(String registrationNumber, double dailyRate) {
        this.registrationNumber = registrationNumber;
        this.dailyRate = dailyRate;
    }

    abstract double calculateRental(int days);
}

class RentalCar extends RentalVehicle {
    RentalCar(String registrationNumber, double dailyRate) {
        super(registrationNumber, dailyRate);
    }

    @Override
    double calculateRental(int days) {
        return days * dailyRate + 500;
    }
}

class RentalBike extends RentalVehicle {
    RentalBike(String registrationNumber, double dailyRate) {
        super(registrationNumber, dailyRate);
    }

    @Override
    double calculateRental(int days) {
        return days * dailyRate;
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {
        // Calculating Different Rental Charges
        RentalVehicle[] vehicles = {
            new RentalCar("MH01AB1234", 1800),
            new RentalBike("MH02CD5678", 500)
        };

        for (RentalVehicle vehicle : vehicles) {
            System.out.println(vehicle.registrationNumber + " : Rs. " + vehicle.calculateRental(3));
        }
    }
}
