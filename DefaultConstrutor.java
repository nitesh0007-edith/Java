package HelloWorld;
class Bike{
    String color;
    String model;

    // Default Constructor
    Bike(){
        color = "Red";
        model = "Yamaha";
    }
}
public class DefaultConstrutor {
    public static void main(String[] args) {
        Bike myBike = new Bike();
        System.out.println("Bike Model: " + myBike.model);
        System.out.println("Bike Color: " + myBike.color);
    }
}
