// Define the interface
interface Motor {
    int capacity = 5;   // data member (in HP)

    void run();
    void consume();
}

// Implement the interface
class WashingMachine implements Motor {

    public void run() {
        System.out.println("Motor is running");
    }

    public void consume() {
        System.out.println("Motor is consuming power");
    }

    public static void main(String[] args) {
        // Create object of the class
        WashingMachine wm = new WashingMachine();

        // Access interface data member through object
        System.out.println("Capacity of the motor is " + wm.capacity + " HP");
    }
}

