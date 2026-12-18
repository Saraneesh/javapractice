class bankaccount{
   static double interest=6;
int accno;
int balance;
bankaccount()
{
    this.accno=0;
    this.balance=0;

}
bankaccount(int accno,int balance)
{
    this.accno=accno;
    this.balance=balance;
}
void interestcal()
{
System.out.println((this.balance*interest/100)+this.balance);
}

}
public class static2 {
    public static void main(String[] args) {
    bankaccount b=new bankaccount(123,1000);
    b.interestcal();
    bankaccount.interest=10;
    b.interestcal();
    }
}
