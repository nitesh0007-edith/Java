package HelloWorld;
import java.util.Date;
import java.awt.*;
public class Basic {
    public static void main(String[] args) {
        // write your code here
        byte myAge = 30;
        int herAge = myAge;
        long viewsCount = 3_123_456_789L;
        float price = 10.99F;
        double price2 = 10.99;
        char letter = 'A';
        boolean isEligible = false;
        Date date = new Date();
        byte x = 1;
        byte y = x;
        x =2;

        Point point1 = new Point(1,1);
        Point point2 = point1;
        point1.x = 2;

        System.out.println(herAge);
        System.out.println(viewsCount);
        System.out.println(price);
        System.out.println(price2);
        System.out.println(letter);
        System.out.println(isEligible);
        System.out.println(date);
        System.out.println(x);
        System.out.println(y);
        System.out.println(point2);
    }
    
}
