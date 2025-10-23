package HelloWorld;
// Parent class
class CalculatorNew1{
    // Method to multiply two integers
    int multiply(int a, int b) {
        return a * b;
    }
}
// Child class which overrides the multiply method
class AdvancedCalculator extends CalculatorNew1{
    @Override
    int multiply(int a, int b) {
        System.out.println("Using Advanced Calculator:");
        return a * b;
    }
}   
public class PolymorphismUsingmethodOverridding {
    public static void main(String[] args) {
        CalculatorNew1 calc1 = new CalculatorNew1();
        System.out.println("Product of 5 and 10 using Basic Calculator: " + calc1.multiply(5, 10)); // Calls multiply from CalculatorNew1

        AdvancedCalculator advCalc = new AdvancedCalculator();
        System.out.println("Product of 5 and 10 using Advanced Calculator: " + advCalc.multiply(5, 10)); // Calls overridden multiply from AdvancedCalculator
    }
}
