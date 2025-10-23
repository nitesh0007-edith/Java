package HelloWorld;
// implementation of abstraction using interface
interface Vehicle{
    void start(); // abstract method
    void stop();  // abstract method
}
class Bike1 implements Vehicle{
    @Override
    public void start() {
        System.out.println("Bike started.");
    }
    @Override
    public void stop() {
        System.out.println("Bike stopped.");
    }
}
class Truck implements Vehicle{
    @Override
    public void start() {
        System.out.println("Truck started.");
    }
    @Override
    public void stop() {
        System.out.println("Truck stopped.");
    }
}
public class AbstractionUsingInterface {
    public static void main(String[] args) {
        Vehicle myBike = new Bike1();
        myBike.start(); // Calls the implemented start method in Bike class
        myBike.stop();  // Calls the implemented stop method in Bike class

        Vehicle myTruck = new Truck();
        myTruck.start(); // Calls the implemented start method in Truck class
        myTruck.stop();  // Calls the implemented stop method in Truck class
    }
}
