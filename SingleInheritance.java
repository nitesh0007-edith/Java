package HelloWorld;
// Parent class
class Animal {
    void eat() {
        System.out.println("This animal eats food.");
    }
} 
// Child class which inherits from Animal
class Dog extends Animal {
    void bark() {
        System.out.println("The dog barks.");
    }
}
public class SingleInheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.bark(); // Calling method from Dog class 
        dog.eat(); // Calling inherited method from Animal class
    }

}
