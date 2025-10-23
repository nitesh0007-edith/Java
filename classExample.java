package HelloWorld; // defining a class named Student
class Student{ // class definition
    int id; // data member id
    String name; // data member name

    void insertRecord(int i, String n){ // method to initialize object
        id = i; // assign parameter i to data member id
        name = n; // assign parameter n to data member name
    }
    void displayName(){ // method to display object data
        System.out.println(id+" "+name); // print id and name
    }
}

class Main{
    public static void main(String args[]){
        Student s1 = new Student(); // creating an object of Student class
        Student s2 = new Student(); // creating another object of Student class
        s1.insertRecord(101,"Nitesh"); // calling method to initialize object
        s2.insertRecord(102,"Annu"); // calling method to initialize object
        s1.displayName(); // calling method to display object data
        s2.displayName(); // calling method to display object data

    }
}
