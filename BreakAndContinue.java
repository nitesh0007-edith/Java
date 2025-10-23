package HelloWorld;

public class BreakAndContinue {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Skipping number 5");
                continue; // skip the rest of the loop when i is 5
            }
            if (i == 8) {
                System.out.println("Breaking the loop at number 8");
                break; // exit the loop when i is 8
            }
            System.out.println("Number: " + i);
        }
    }
}
