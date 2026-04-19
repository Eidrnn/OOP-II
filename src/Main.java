public class Main {
    public static void main(String[] args) {

        // Create a Sedan object
        Sedan mySedan = new Sedan("Toyota", 180, 50, 4, "Automatic", 450);

        // Start engine
        mySedan.startEngine();

        // Demonstrating OVERRIDING
        // Calls Sedan's version of accelerate()
        mySedan.accelerate();

        // Demonstrating OVERLOADING
        // Calls Vehicle's overloaded method
        mySedan.accelerate();

        // Stop the car
        mySedan.stop();

        // Display info
        mySedan.displayInfo();
    }
}
