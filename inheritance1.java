import java.*;
class employee{
    Scanner sc=new Scanner(System.in);

    int id,salary;
    String name;
    employee(){
    this.id=0;
    this.name=null;
    this.salary=0;
     }

    employee(int id,String name,int salary)
{
    this.id=id;
    this.name=name;
    this.salary=salary;
}
void update()
{
    System.out.println("Enter ID");
    this.id=sc.nextInt();
    System.out.println("name");
    this.name=sc.nextline();
    System.out.println("Basic Salary");
    this.salary=sc.nextInt();

    


}
void details()
{
    System.out.println("ID "+this.id);
    System.out.println("name "+this.name);
    System.out.println("Total Salary "+totalsalary);

}

}
class manager extends employee{
            Scanner sc=new Scanner(System.in);

    int bonus,team;
manager()
{super();
    this.bonus=0;
    this.team=0;

}
manager(int id,String name,int team,int salary,int bonus)
{
    super(int id,String name,int salary);
    this.team=team;
    this.salary=salary;
    this.bonus=bonus;
}
void update()
{
    System.out.println("Enter ID");
    this.id=sc.nextInt();
    System.out.println("name");
    this.name=sc.nextline();
    System.out.println("Basic Salary");
    this.salary=sc.nextInt();
    System.out.println("Bonus");
    this.bonus=sc.nextInt();
    System.out.println("Team");
    this.team=sc.nextInt();



}
void details()
{
    System.out.println("ID "+this.id);
    System.out.println("name "+this.name);
    int totalsalary= this.salary+(this.salary*this.bonus/100);
    System.out.println("Total Salary "+totalsalary);
    System.out.println("team "+this.team);

}
}

public class inheritance1 {
    public static void main(String[] args) {
        manager mn=new manager();
       mn.update();
       mn.details();
    }
}
