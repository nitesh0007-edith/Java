package HelloWorld;
import java.util.Scanner;
public class loops {
    public static void main(String[] args) {
        // for loop
        for (int i = 0; i < 5; i++) {
            System.out.println("For Loop iteration: " + i);
        }

        // while loop
        int j = 0;
        while (j < 5) {
            System.out.println("While Loop iteration: " + j);
            j++;
        }
        Scanner scanner = new Scanner(System.in);
        String input = "";
        while(!input.equals("quit")) {
            System.out.print("Type 'quit' to quit: ");
            input = scanner.nextLine().toLowerCase();
            System.out.println("You typed: " + input);
        }
        scanner.close();

        // do-while loop
        int k = 0;
        do {
            System.out.println("Do-While Loop iteration: " + k);
            k++;
        } while (k < 5);

        do{
            System.out.print("Type 'quit' to quit: ");
            input = scanner.nextLine().toLowerCase();
            System.out.println("You typed: " + input);
        }while (!input.equals("quit")); // at least one execution and check condition at end
        scanner.close();

        // For - each loop
        String[] fruits = {"Apple", "Banana", "Cherry"};
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
    }
    
}
