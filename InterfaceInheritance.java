package HelloWorld;
// Demonstration of interface inheritance
interface A {
    void methodA();
}
interface B extends A {
    void methodB();
}
class C implements B {
    @Override
    public void methodA() {
        System.out.println("Implementation of methodA from interface A");
    }
    @Override
    public void methodB() {
        System.out.println("Implementation of methodB from interface B");
    }
}
public class InterfaceInheritance {
    public static void main(String[] args) {
        C obj = new C();
        obj.methodA(); // Calls method from interface A
        obj.methodB(); // Calls method from interface B
    }
}
