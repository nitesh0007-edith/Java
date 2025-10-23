package HelloWorld;
// Parent class
class Animal2 {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}
// Child class which overrides the sound method
class Dog2 extends Animal2 {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}
// Class demonstrating method overloading
class Calculator1 {
    // Method to add two integers
    int add(int a, int b) {
        return a + b;
    }
    // Overloaded method to add two doubles
    double add(double a, double b) {
        return a + b;
    }
}
public class MethodOveridingVSMethodOverloading {
    public static void main(String[] args) {
        Dog2 dog = new Dog2();
        dog.sound(); // Calls the overridden method in Dog class

        Calculator1 calc = new Calculator1();
        System.out.println("Sum of 5 and 10: " + calc.add(5, 10)); // Calls add(int, int)
        System.out.println("Sum of 5.5 and 10.5: " + calc.add(5.5, 10.5)); // Calls add(double, double)
    }
}
