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
// Another child class which inherits from Animal
class Cat extends Animal {
    void meow() {
        System.out.println("The cat meows.");
    }
}
public class hirerarchicalInheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.bark(); // Calling method from Dog class
        dog.eat(); // Calling inherited method from Animal class

        Cat cat = new Cat();
        cat.meow(); // Calling method from Cat class
        cat.eat(); // Calling inherited method from Animal class
    }
}
