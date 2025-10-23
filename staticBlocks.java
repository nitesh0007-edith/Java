package HelloWorld;
// This class demonstrates the use of static blocks in Java
class StaticBlockExample {
    // Static block
    static {
        System.out.println("Static block executed: Class is being loaded.");
    }
    StaticBlockExample() {
        System.out.println("Constructor executed: Object is being created.");
    }
}
public class staticBlocks {
    public static void main(String[] args) {
        System.out.println("Main method started.");
        StaticBlockExample example = new StaticBlockExample();
        System.out.println("Main method ended.");
    } 
}
