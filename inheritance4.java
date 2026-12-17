class person{
    String name;
    int age;
    person(String name,int age){
            this.name=name;
            this.age=age;
    }
    void display()
    {
        System.out.println("name "+this.name);
        System.out.println("age "+this.age);

    }


}
class student extends person{
    int roll;
    String dept;
    student(String name,int age,int roll,String dept)
    {
        super(name,age);
        this.roll=roll;
        this.dept=dept;
    }
 @Override
 void display()
 {
        super.display();
        System.out.println("roll "+ this.roll);
        System.out.println("dept "+this.dept);

 }
}
class graduate extends student{
    float cgpa;
    String thesis;
    graduate(String name,int age,int roll,String dept,float cgpa,String thesis)
    {
        super(name,age,roll,dept);
        this.cgpa=cgpa;
        this.thesis=thesis;
    }
     @Override
 void display()
 {
        super.display();
        System.out.println("cgpa "+ this.cgpa);
        System.out.println("thsesis "+this.thesis);

 }
}
public class inheritance4{
    public static void main(String args[])
    {
    graduate g=new graduate("sara",19,151,"cse",8.4f,"smart food");
    g.display();
    }
}
