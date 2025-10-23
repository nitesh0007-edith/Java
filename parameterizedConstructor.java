package HelloWorld;
class NewStudent{
    String name;
    int age;

    // Parameterized Constructor
    NewStudent(String studentName, int studentAge){
        name = studentName;
        age = studentAge;
    }
    // Method to display student details
    void displayDetails(){
        System.out.println("Name: " + name + ", Age: " + age);
}
}
public class parameterizedConstructor {
    public static void main(String[] args) {
        // Creating objects using parameterized constructor
        NewStudent student1 = new NewStudent("John", 20);
        NewStudent student2 = new NewStudent("Jane", 22);

        // Displaying student details
        student1.displayDetails();
        student2.displayDetails();
    }
}
