package HelloWorld;
// This class demonstrates the use of static nested inner classes in Java
class OuterClass {
    static class StaticNestedClass {
        void display() {
            System.out.println("Inside static nested inner class");
        }
    }
}
public class StaticNestedInnerClass {
    public static void main(String[] args) {
        OuterClass.StaticNestedClass nestedObject = new OuterClass.StaticNestedClass();
        nestedObject.display(); // Calls the method of the static nested inner class
    }
}
