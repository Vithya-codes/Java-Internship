import java.util.*;
interface BankOperations{
    void deposit(double amount);
    void withdraw(double amount);
}
class BankAccount implements BankOperations{
    String accountHolder;
    int accountNumber;
    private double balance;
    ArrayList<String> transactions=new ArrayList<>();
    BankAccount(String accountHolder,int accountNumber,double balance){
        this.accountHolder=accountHolder;
        this.accountNumber=accountNumber;
        this.balance=balance;
    }
void displayDetails(){
    System.out.println("Account Holder:"+accountHolder);
    System.out.println("Account Number:"+accountNumber);
    System.out.println("Balance:"+balance);
}
@Override
public void deposit(double amount){
    if(amount>0){
    balance=balance+amount;
    transactions.add("Deposited:"+amount);
}
else{
    System.out.println("Enter a valid amount");
}
}
@Override
public void withdraw(double amount){
    if(amount>0 && amount<=balance){
        balance=balance-amount;
        System.out.println("Withdrawal amount:"+amount);
        System.out.println("Balance:"+balance);
        transactions.add("Withdrawn: "+amount);
    }
    else{
        System.out.println("Insufficient balance");
    }
}
void checkBalance(){
    System.out.println("Balance:"+balance);
}
void transactionHistory(){
    System.out.println("----TRANSACTION HISTORY----");
    for(String t:transactions){
        System.out.println(t);
    }
}
public double getBalance(){
    return balance;
}
void calculateInterest(){
    System.out.println("General bank interest");
}
}
class SavingsAccount extends BankAccount{
    double interestRate=7.0;
    SavingsAccount(String name,int number,double balance){
        super(name,number,balance);
    }
    void displayInterest(){
        System.out.println("Interest Rate:"+interestRate+"%");
    }
    @Override
    void calculateInterest(){
    double interest = getBalance()*0.07;
    System.out.println("Savings Interest:"+interest);
}
}
public class BankManagementSystem{
    public static void main(String args[]){
       Scanner sc = new Scanner(System.in);

        BankAccount b = new BankAccount("Ravi", 1001, 5000);

        int choice;

        while (true) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    b.displayDetails();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    b.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = sc.nextDouble();
                    b.withdraw(withdrawAmount);
                    break;

                case 4:
                    b.checkBalance();
                    break;

                case 5:
                    b.transactionHistory();
                    break;

                case 6:
                    System.out.println("Thank you for using our bank system!");
                    sc.close();
                    return;

                default:
                   System.out.println("Invalid choice. Try again.");
    }
}
    }
}