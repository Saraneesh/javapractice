import java.util.Scanner;

class BankAccount{
    String accountHolder;
    int accountNumber;
    private float balance;
        BankAccount(accountHolder,accountNumber,balance)
        {
            this.accountHolder=accountHolder;
            this.accountNumber=accountNumber;
        this.balance=balance;
    }
    static Display(int accountNumber)
    {
        System.out.println("Account holder : "+ this.accountNumber);
        System.out.println("Account Holder name : "+ this.accountHolder);
        System.out.println("Balance : "+this.balance);

    }
    static deposit(int depositamount ,int accountNumber)
    {
        if(depositamount<1)
        {
            System.out.println("Enter amount above 0");
        }
        else
        {
        this.balance+=depositamount;
        System.out.println("Deposited sucessfully");
        System.out.println("Balance: "+ this.balance);
        }
    }
    
    static withdraw(int amount,int accountNumber)
    {
        this.balance-=amount;
        System.out.println("Withdrawed sucessfully");
        System.out.println("Balance: "+ this.balance);
    }
    
}

public class chatproblem3 {
    public static void main(String[] args) {
        int n;
        Scanner sc=new Scanner(System.in);
        BankAccount[] accounts =new BankAccount[100];
        while(1)
        {
            System.out.println("1. Register new account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Display");
           

            System.out.println("Enter your choice");
            n=sc.nextInt();
            int count=0;
            if(n==1)
            {
             System.out.println("Enter account number");
             int acno=sc.nextInt();
             System.out.println("Enter name");
             String name=sc.nextLine();
            System.out.println("Deposit amount");
            int amount=sc.nextInt();
            accounts[count] =new BankAccount(name,acno,amount);
            count++;
            }
            else if(n==2)
            {
                System.out.println("Enter acount number");
            }
        }

    }
}
