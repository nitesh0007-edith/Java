package HelloWorld;
// Interface demonstrating abstraction with default and static methods
interface carInterface {
    void start();
    void stop();

    // Default method
    default void honk() {
        System.out.println("Beep Beep!");   
    }
    // Static method
    static void service() {
        System.out.println("Car is being serviced.");
    }
}
class SportsCar implements carInterface {
    // calling the static method from interface
    static {
        carInterface.service();
    }
    // calling the default method from interface
    void useHonk() {
        honk();
    }
    @Override
    public void start() {
        System.out.println("Sports car started.");
    }
    @Override
    public void stop() {
        System.out.println("Sports car stopped.");
    }
    // honk() method is inherited from the interface
    
}
public class Interface {
    public static void main(String[] args) {
        SportsCar myCar = new SportsCar();
        myCar.start(); // Calls the implemented start method
        myCar.useHonk(); // Calls the default honk method from interface
        myCar.stop();  // Calls the implemented stop method
    }
}
