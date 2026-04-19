public class Sedan extends Vehicle implements Automobile {

    private int numberOfDoors;
    private String transmissionType;
    private double trunkCapacity;
    private boolean engineOn;

    public Sedan(String brand, double maxSpeed, double fuelLevel,
                 int numberOfDoors, String transmissionType, double trunkCapacity) {
        super(brand, maxSpeed, fuelLevel);
        this.numberOfDoors = numberOfDoors;
        this.transmissionType = transmissionType;
        this.trunkCapacity = trunkCapacity;
        this.engineOn = false;
    }

    // Vehicle methods
    @Override
    public void accelerate() {
        if (engineOn && fuelLevel > 0) {
            speed += 15;
            if (speed > maxSpeed) speed = maxSpeed;
            fuelLevel -= 3;
            System.out.println("Sedan accelerating smoothly...");
        } else {
            System.out.println("Start engine or refuel!");
        }
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Sedan stopped.");
    }

    @Override
    public void gas(double amount) {
        fuelLevel += amount;
        System.out.println("Sedan refueled.");
    }

    // Automobile methods
    @Override
    public void openDoor(int doorNumber) {
        System.out.println("Opening door " + doorNumber);
    }

    @Override
    public void closeDoor(int doorNumber) {
        System.out.println("Closing door " + doorNumber);
    }

    @Override
    public void startEngine() {
        engineOn = true;
        System.out.println("Sedan engine started.");
    }

    @Override
    public void stopEngine() {
        engineOn = false;
        System.out.println("Sedan engine stopped.");
    }

    @Override
    public void changeGear(int gear) {
        System.out.println("Sedan changing to gear " + gear);
    }

    @Override
    public void openTrunk() {
        System.out.println("Sedan trunk opened.");
    }

    @Override
    public void closeTrunk() {
        System.out.println("Sedan trunk closed.");
    }
}
