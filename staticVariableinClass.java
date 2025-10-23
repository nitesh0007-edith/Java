package HelloWorld;
// Class with static variable
class MyClass {
    int value; // instance variable
    static int staticVariable = 42; // static variable
    // parameterized constructor to initialize static variable
    MyClass(int value) {
        this.value = value;
        staticVariable++;
    }
    public void display() {
        System.out.println("Instance Value: " + value);
        System.out.println("Static Variable: " + staticVariable);
    }
    
}
public class staticVariableinClass {
    public static void main(String[] args) {
        MyClass obj1 = new MyClass(10);
        obj1.display(); // Displays instance value and static variable

        MyClass obj2 = new MyClass(20);
        obj2.display(); // Displays instance value and updated static variable

        MyClass obj3 = new MyClass(30);
        obj3.display(); // Displays instance value and updated static variable
    }
}
