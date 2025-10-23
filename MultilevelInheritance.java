package HelloWorld;
// Grandparent class
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
}
// Parent class which inherits from Animal
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}
// Child class which inherits from Dog & using superclass methods

class Puppy extends Dog {
    // Method specific to Puppy class
    void weep() {
        System.out.println("The puppy weeps.");
    }
}    
public class MultilevelInheritance {
    public static void main(String[] args) {
        Puppy puppy = new Puppy();
        puppy.weep(); // Calling method from Puppy class
        puppy.bark(); // Calling inherited method from Dog class
        puppy.eat(); // Calling inherited method from Animal class
    }
}
