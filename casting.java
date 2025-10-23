package HelloWorld;

public class casting {
    public static void main(String[] args) {
        // implicit casting
        // byte > short > int > long > float > double
        short x = 1;
        int y = x + 2;
        double z =  3.5;
        double w = z + 2;
        int a = (int)z + 2; // explicit casting
        String aa = "1";
        Integer ab = Integer.parseInt(aa) + 2; // string to int
        System.out.println(y);
        System.out.println(w);
        System.out.println(a);
        System.out.println(ab);
    }
}
