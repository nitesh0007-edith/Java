package HelloWorld;
// This class demonstrates the use of local inner classes in Java
class OuterClassNew {
    void display() {
        // Local inner class defined within a method
        class LocalInner {
            final int localVar = 10; // Local variable of the method
            void show() {
                System.out.println("Inside local inner class"+", localVar = " + localVar);
            }
        }
        //localVar = localVar + 10; // Modifying local variable (must be effectively final in Java 8+)
        LocalInner localInner = new LocalInner();
        localInner.show(); // Calls the method of the local inner class
    }     
}
public class LocalInnerClass {
    public static void main(String[] args) {
        OuterClassNew outerObject = new OuterClassNew();
        outerObject.display(); // Calls the method that contains the local inner class
    }
}
