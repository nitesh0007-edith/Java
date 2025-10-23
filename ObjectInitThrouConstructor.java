package HelloWorld;
class StudentNew{
    int id;
    String name;
    // Constructor with parameters to initialize object
    public StudentNew(int i, String n){
        this.id = i; // 'this' keyword to refer to current object's id
        this.name = n;
    }
    // Method to display object data
    public void display(){
        System.out.println("ID: " + id + ", Name: " + name);
    }
}
public class ObjectInitThrouConstructor {
    public static void main(String[] args) {
        // Creating objects and initializing through constructor
        StudentNew student1 = new StudentNew(1, "Alice");
        StudentNew student2 = new StudentNew(2, "Bob");

        // Displaying object data
        student1.display();
        student2.display();
    }
}
