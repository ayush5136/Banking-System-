class Bank{
    String bankName;
    String branch;

    Bank(String bankName, String branch){
        this.bankName = bankName;
        this.branch = branch;
    }
}

class AccountHolder extends Bank{
    
    String name;
    private  int accountNumber;
    private int IFSC_Code;
    private double balance;
    private int pin;

    AccountHolder(String bankName, String branch, String name, int accountNumber, int IFSC_Code, double balance, int pin){
        super(bankName, branch);
        this.name = name;
        this.accountNumber = accountNumber;
        this.IFSC_Code = IFSC_Code;
        this.balance = balance;
        this.pin = pin;

    }
    void displayDetails(){
        System.out.println("Bank Name: " + bankName);
        System.out.println("Branch: " + branch);
        System.out.println("Account Holder Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("IFSC Code: " + IFSC_Code);
        System.out.println("Balance: " + balance);
    }

    void deposit(double amount){
        balance += amount;
        System.out.println("Amount deposited in your saving A/c: " + amount);
       
    }

    void withdraw(double amount, int enteredPin){
        if(enteredPin == pin){
            if(amount <= balance){
                balance -= amount;
                System.out.println("Amount withdrawn from your saving A/c: " + amount);
                
            } else {
                System.out.println("Insufficient balance.");
            }
        } else {
            System.out.println("Incorrect PIN. Transaction failed.");
        }
    }
    void checkBalance(int enteredPin){
        if(enteredPin == pin){
            System.out.println("Current balance: " + balance);
        } else {
            System.out.println("Incorrect PIN. Cannot display balance.");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        AccountHolder accountHolder1 = new AccountHolder("State Bank of India", "Mumbai", "John Doe", 123456789, 987654321, 5000.0, 1234);
        
        
        accountHolder1.deposit(2000.0);
        accountHolder1.checkBalance(1234);
    }
}