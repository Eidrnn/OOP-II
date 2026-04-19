public abstract class Vehicle {

    // Common attributes
    protected String brand;
    protected double speed;
    protected double fuelLevel;
    protected double maxSpeed;

    // Constructor
    public Vehicle(String brand, double maxSpeed, double fuelLevel) {
        this.brand = brand;
        this.maxSpeed = maxSpeed;
        this.fuelLevel = fuelLevel;
        this.speed = 0;
    }

    // Abstract methods (must be implemented by subclasses)
    public abstract void accelerate();

    public abstract void stop();

    public abstract void gas(double amount);

    // Optional: common method
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
        System.out.println("Fuel Level: " + fuelLevel);
    }
}