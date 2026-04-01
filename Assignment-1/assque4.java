import java.util.Scanner; 
// BankAccount class 
class BankAccount { 
double balance; 

BankAccount(double initialBalance) { 
balance = initialBalance; 
} 

void deposit(double amount) { 
balance = balance + amount; 
System.out.println("Amount deposited: " + amount); 
} 

void withdraw(double amount) { 
if (amount <= balance) { 
balance = balance - amount; 
System.out.println("Amount withdrawn: " + amount);
} else { 
System.out.println("Insufficient balance"); 
} 
} 
// Method to check balance 
void checkBalance() { 
System.out.println("Current Balance: " + balance); 
} 
} 
public class assque4 { 
public static void main(String[] args) { 
Scanner sc = new Scanner(System.in); 
System.out.print("Enter initial balance: "); 
double initial = sc.nextDouble(); 
BankAccount account = new BankAccount(initial); 
System.out.print("Enter amount to deposit: "); 
double depositAmount = sc.nextDouble(); 
account.deposit(depositAmount); 
System.out.print("Enter amount to withdraw: "); 
double withdrawAmount = sc.nextDouble(); 
account.withdraw(withdrawAmount); 
account.checkBalance(); 
sc.close(); 
} 
}

    