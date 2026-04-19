public interface Automobile {

    int DEFAULT_DOORS = 4;

    void openDoor(int doorNumber);

    void closeDoor(int doorNumber);

    void startEngine();

    void stopEngine();

    void changeGear(int gear);

    void openTrunk();

    void closeTrunk();
}
