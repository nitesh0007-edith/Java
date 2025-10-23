package HelloWorld;

public class PrimitivesDemo {
    public static void main(String[] args) {
        int a = 10;
        long big = 10L;            // long literal
        double pi = 3.14159;
        float f = 2.5f;            // f required
        char ch = 'Z';
        boolean flag = true;

        // Widening (implicit)
        double d = a;              // int -> double

        // Narrowing (explicit)
        int truncated = (int) 3.99; // becomes 3

        // Wrappers + autoboxing
        Integer boxed = a;         // autobox
        int unboxed = boxed;       // unbox

        // Beware NPE:
        Integer maybeNull = null;
        // int x = maybeNull;      // throws NullPointerException if uncommented

        // String basics
        String s1 = "hello";
        String s2 = new String("hello"); // creates new object (usually avoid)
        System.out.println(s1.equals(s2));     // true
        System.out.println(s1 == s2);          // false (different objects)
    }
}
