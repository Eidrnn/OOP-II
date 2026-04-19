public class Motorcycle extends Vehicle {

    private boolean hasHelmet;

    public Motorcycle(String brand, double maxSpeed, double fuelLevel, boolean hasHelmet) {
        super(brand, maxSpeed, fuelLevel);
        this.hasHelmet = hasHelmet;
    }

    @Override
    public void accelerate() {
        if (fuelLevel > 0) {
            speed += 20; // faster acceleration
            if (speed > maxSpeed) {
                speed = maxSpeed;
            }
            fuelLevel -= 2;
            System.out.println("Motorcycle accelerating quickly...");
        } else {
            System.out.println("No fuel!");
        }
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Motorcycle stopped.");
    }

    @Override
    public void gas(double amount) {
        fuelLevel += amount;
        System.out.println("Motorcycle refueled by " + amount);
    }
}