public class BankAcc {
//
//    4. Bank Account
//
//    Goal: Use constructor and update object state.
//    Instructions:
//
//    Class BankAccount with attributes: accountNumber, balance
//
//    Constructor to set account number and initial balance
//
//    Methods:
//
//    deposit(double amount)
//
//    withdraw(double amount)
//
//    displayBalance()

    int accNumber;
    double balance;

    public BankAcc(){
        this.balance = 0;
    }
    public BankAcc(double balance){
        this.balance = balance;
    }

    public void deposit(double amount){
        balance = balance + amount;
        System.out.println("new balance: " + balance);
    }

    void withdraw(double amount){
        balance -= amount;;
    }

    void displayBalance(){
        System.out.println("your balance : " + balance);
    }
}
