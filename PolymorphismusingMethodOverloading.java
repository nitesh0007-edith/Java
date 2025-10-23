package HelloWorld;
// Class demonstrating method overloading
class CalculatorNew{
    // Method to multiply two integers
    int multiply(int a, int b) {
        return a * b;
    }
    // Overloaded method to multiply three integers
    int multiply(int a, int b, int c) {
        return a * b * c;
    }
    // Overloaded method to multiply two doubles
    double multiply(double a, double b) {
        return a * b;
    }
}
public class PolymorphismusingMethodOverloading {
    public static void main(String[] args) {
        CalculatorNew calc = new CalculatorNew();
        System.out.println("Product of 5 and 10: " + calc.multiply(5, 10)); // Calls multiply(int, int)
        System.out.println("Product of 2, 3 and 4: " + calc.multiply(2, 3, 4)); // Calls multiply(int, int, int)
        System.out.println("Product of 5.5 and 10.5: " + calc.multiply(5.5, 10.5)); // Calls multiply(double, double)
    }
}
