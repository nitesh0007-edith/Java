package HelloWorld;
// This class demonstrates the use of non-static inner classes in Java
class Outer_new{
    class Inner{
        void display(){
            System.out.println("Inside non-static inner class");
        }
    }
}
public class NonStaticInnerClass {
    public static void main(String[] args) {
        Outer_new outerObject = new Outer_new();
        Outer_new.Inner innerObject = outerObject.new Inner();
        innerObject.display(); // Calls the method of the non-static inner class
    }
}
