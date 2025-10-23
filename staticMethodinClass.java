package HelloWorld;
// This class demonstrates a static method in a class context
class Utility {
    // Static method to add two integers
    public static int add(int a, int b) {
        return a + b;
    }
}
public class staticMethodinClass {
    public static void main(String[] args) {
        int sum = Utility.add(5, 10); // Calling the static method without creating an instance
        System.out.println("Sum of 5 and 10 is: " + sum);
    }
}
