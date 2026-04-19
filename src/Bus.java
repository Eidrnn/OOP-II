public class Bus extends Vehicle {

    private int passengerCapacity;

    public Bus(String brand, int speed, double fuelLevel, int passengerCapacity) {
        super(brand, speed, fuelLevel);
        this.passengerCapacity = passengerCapacity;
    }

    @Override
    public void accelerate() {
        if (fuelLevel > 0) {
            speed += 10; // slower acceleration
            if (speed > maxSpeed) {
                speed = maxSpeed;
            }
            fuelLevel -= 5;
            System.out.println("Bus accelerating slowly...");
        } else {
            System.out.println("No fuel!");
        }
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Bus stopped.");
    }

    @Override
    public void gas(double amount) {
        fuelLevel += amount;
        System.out.println("Bus refueled by " + amount);
    }
}
