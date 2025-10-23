package HelloWorld;
class Account{
    int acc_no;
    String name;
    float amount;
    void insert(int a, String n, float amt){
        acc_no = a;
        name = n;
        amount = amt;
    }
    void deposit(float amt){
        amount += amt;
        System.out.println(amt + " deposited");
    } 
    void withdraw(float amt){
        if(amount < amt){
            System.out.println("Insufficient Balance");
        } else {
            amount -= amt;
            System.out.println(amt + " withdrawn");
        }
    }
    void checkBalance(){
        System.out.println("Balance: " + amount);
    }  
    void display(){ 
        System.out.println("Account No: " + acc_no + ", Name: " + name + ", Amount: " + amount);
    }
}
public class TestAccount {
    public static void main(String[] args) {
        Account acc1 = new Account();
        Account acc2 = new Account();
        
        acc1.insert(1001, "Alice", 5000.0f);
        acc2.insert(1002, "Bob", 3000.0f);
        
        acc1.deposit(1500.0f);
        acc1.withdraw(2000.0f);
        acc1.checkBalance();
        acc1.display();
        
        acc2.deposit(1000.0f);
        acc2.withdraw(5000.0f); // This should show insufficient balance
        acc2.checkBalance();
        acc2.display();
    }
    
}
