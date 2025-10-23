package HelloWorld;
// Implementation of abstraction using abstract class
abstract class Car{
    // Abstract method (does not have a body)
    abstract void start();
    
    // Regular method
    void stop() {
        System.out.println("Car stopped.");
    }
}
class Sedan extends Car{
    @Override
    void start() {
        System.out.println("Sedan car started.");
    }
}

class SUV extends Car{
    @Override
    void start() {
        System.out.println("SUV car started.");
    }
}

public class Abstraction {
    public static void main(String[] args) {
        Car mySedan = new Sedan();
        mySedan.start(); // Calls the implemented start method in Sedan class
        mySedan.stop();  // Calls the regular stop method from Car class

        Car mySUV = new SUV();
        mySUV.start(); // Calls the implemented start method in SUV class
        mySUV.stop();  // Calls the regular stop method from Car class
    }
}
