// Abstract parent class representing a general activity
abstract class Activity {
    String name;
    int duration; // duration in minutes

    // Constructor to initialize shared data
    public Activity(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }

    // Abstract method
    public abstract double calculateEnergy();
}

// Subclass for Jogging
class Jogging extends Activity {

    public Jogging(String name, int duration) {
        super(name, duration); // call parent constructor
    }

    // Override method to calculate calories burned
    @Override
    public double calculateEnergy() {
        // jogging burns more calories per minute
        return duration * 9.5;
    }
}

// Subclass for Yoga
class Yoga extends Activity {

    public Yoga(String name, int duration) {
        super(name, duration);
    }

    // Override method for yoga calories
    @Override
    public double calculateEnergy() {
        return duration * 4.0;
    }
}

// Main class
public class FitnessActivitySystem {

    public static void main(String[] args) {

        // Array of Activity (polymorphism)
        Activity[] activities = {
                new Jogging("Morning Jog", 25),
                new Yoga("Evening Yoga", 40)
        };

        // Loop through activities and print results
        for (Activity a : activities) {
            System.out.println(a.name + " burned " + a.calculateEnergy() + " calories.");
        }
    }
}