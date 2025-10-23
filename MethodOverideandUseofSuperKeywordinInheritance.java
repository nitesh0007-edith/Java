package HelloWorld;
// Parent class
class Animal1 {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}
// Child class which overrides the sound method
class Dog1 extends Animal1 {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
    void parentSound() {
        super.sound(); // Calling the parent class method
    }
}
public class MethodOverideandUseofSuperKeywordinInheritance {
    public static void main(String[] args) {
        Dog1 dog = new Dog1();
        dog.sound(); // Calls the overridden method in Dog class
        dog.parentSound(); // Calls the parent class method using super
        
    }
}
