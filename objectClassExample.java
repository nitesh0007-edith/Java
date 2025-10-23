package HelloWorld;
class Employee{
    int id;
    String name;
    float salary;
    void insertRecord(int i, String n, float s){
        id = i;
        name = n;
        salary = s;
    }
    void displayRecord(){
        System.out.println("ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}
public class objectClassExample {
    public static void main(String[] args) {
        Employee emp1 = new Employee();
        Employee emp2 = new Employee();
        emp1.insertRecord(1, "John Doe", 50000.0f);
        emp2.insertRecord(2, "Jane Smith", 60000.0f);
        emp1.displayRecord();
        emp2.displayRecord();  
    }
}
