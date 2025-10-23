package HelloWorld;
// This class demonstrates the use of anonymous inner classes in Java
interface Sample {
    void display();
}

public class AnonymousInnerClass {
    public static void main(String[] args) {
        // Creating an anonymous inner class that implements the Sample interface
        Sample sampleObject = new Sample() {
            @Override
            public void display() {
                System.out.println("Inside anonymous inner class");
            }
        };
        sampleObject.display(); // Calls the method of the anonymous inner class
}
}
