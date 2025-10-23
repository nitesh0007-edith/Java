package HelloWorld;

public class string {
    public static void main(String[] args){
        System.out.println("Hello world 1");

        String  msg = new String("Hello world 2");

        String msg2 = "Hellooooo" +" "+ "World" + "!!";

        String msg3 = "     Hellooooo" +" "+ "World" + "!!    ";



        System.out.println(msg);
        System.out.println(msg2);
        System.out.println(msg2.endsWith("!!"));
        System.out.println(msg2.startsWith("!!"));
        System.out.println(msg2.length());
        System.out.println(msg2.indexOf("o"));
        System.out.println(msg2.indexOf("sky"));
        System.out.println(msg2.replace("!","*"));
        System.out.println(msg2); // because String are immutable
        System.out.println(msg2.toLowerCase());
        System.out.println(msg2.toUpperCase());
        System.out.println(msg3);
        System.out.println(msg3.trim());

    }
}
