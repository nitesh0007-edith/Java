package HelloWorld;
import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine().trim(); // read user input and remove leading/trailing spaces
        System.out.println("Hello, " + name + "!");
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        System.out.println("You are " + age + " years old.");
        scanner.close();
    }
}
