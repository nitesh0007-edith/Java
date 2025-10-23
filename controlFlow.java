package HelloWorld;

public class controlFlow {
    public static void main(String[] args) {
        
        int temperature = 22;
        if (temperature > 30) {
            System.out.println("It's a hot day");
        } else if (temperature >= 20 && temperature <= 30) {
            System.out.println("It's a nice day");
        } else {
            System.out.println("It's cold");
        }

        // Simplifying nested if-else
        int income = 45000;
        String category = (income > 50000) ? "High income" : "Low income";
        System.out.println(category);

        // Ternary operator
        int age = 18;
        String eligibility = (age >= 18) ? "Eligible to vote" : "Not eligible to vote";
        System.out.println(eligibility);
        
        // Switch statement

        String role = "admin";
        switch (role) {
            case "admin":
                System.out.println("You have full access");
                break;
            case "editor":
                System.out.println("You can edit content");
                break;
            case "viewer":
                System.out.println("You can view content");
                break;
            default:
                System.out.println("Role not recognized");
                break;
        }
    }
    
}
