public class SportsCar extends Vehicle implements Automobile {

    private int numberOfDoors;
    private boolean turboEnabled;
    private boolean engineOn;

    public SportsCar(String brand, double maxSpeed, double fuelLevel,
                     int numberOfDoors, boolean turboEnabled) {
        super(brand, maxSpeed, fuelLevel);
        this.numberOfDoors = numberOfDoors;
        this.turboEnabled = turboEnabled;
        this.engineOn = false;
    }

    // Vehicle methods
    @Override
    public void accelerate() {
        if (engineOn && fuelLevel > 0) {
            if (turboEnabled) {
                speed += 40; // aggressive acceleration
                fuelLevel -= 6;
                System.out.println("SportsCar turbo acceleration!");
            } else {
                speed += 25;
                fuelLevel -= 4;
                System.out.println("SportsCar accelerating fast...");
            }

            if (speed > maxSpeed) speed = maxSpeed;

        } else {
            System.out.println("Start engine or refuel!");
        }
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("SportsCar stopped instantly.");
    }

    @Override
    public void gas(double amount) {
        fuelLevel += amount;
        System.out.println("SportsCar refueled.");
    }

    // Automobile methods
    @Override
    public void openDoor(int doorNumber) {
        System.out.println("SportsCar door " + doorNumber + " opened (scissor style 😎)");
    }

    @Override
    public void closeDoor(int doorNumber) {
        System.out.println("SportsCar door " + doorNumber + " closed.");
    }

    @Override
    public void startEngine() {
        engineOn = true;
        System.out.println("SportsCar engine roars to life!");
    }

    @Override
    public void stopEngine() {
        engineOn = false;
        System.out.println("SportsCar engine off.");
    }

    @Override
    public void changeGear(int gear) {
        System.out.println("SportsCar shifting quickly to gear " + gear);
    }

    @Override
    public void openTrunk() {
        System.out.println("SportsCar trunk opened (small space).");
    }

    @Override
    public void closeTrunk() {
        System.out.println("SportsCar trunk closed.");
    }
}