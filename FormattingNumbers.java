package HelloWorld;

import java.text.NumberFormat;

public class FormattingNumbers {
    public static void main(String[] args) {
        // $123,456.78
        // 0.1 = 10%
        NumberFormat currency = NumberFormat.getCurrencyInstance(); // $
        String res = currency.format(123456.78);
        System.out.println(res);

        NumberFormat percent = NumberFormat.getPercentInstance(); // 0.1 = 10% 
        String res2 = percent.format(0.1);
        System.out.println(res2);

        String res3 = NumberFormat.getPercentInstance().format(0.1111); // Method chaining
        System.out.println(res3);
    }
}
