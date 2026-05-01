// Parent class for all rides
class Ride {
    double distance; // distance of ride

    // Constructor
    public Ride(double distance) {
        this.distance = distance;
    }

    // Method to be overridden
    public double calculateFare() {
        return 0;
    }
}

// Child class for standard rides
class StandardRide extends Ride {

    public StandardRide(double distance) {
        super(distance); // pass value to parent
    }

    // Override fare calculation
    @Override
    public double calculateFare() {
        return distance * 2.0; // basic rate
    }
}

// Child class for premium rides
class PremiumRide extends Ride {

    public PremiumRide(double distance) {
        super(distance);
    }

    // Override fare calculation
    @Override
    public double calculateFare() {
        // higher rate for premium
        return distance * 4.5;
    }
}

// Main class
public class RideFareSystem {

    public static void main(String[] args) {

        // Using polymorphism
        Ride[] rides = {
                new StandardRide(5),
                new PremiumRide(5)
        };

        // Loop and print fare
        for (Ride r : rides) {
            System.out.println("Fare: $" + r.calculateFare());
        }
    }
}