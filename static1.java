class students{
    int id;
    String name;
    static int count=0;
    students()
    {
        this.id=0;
        this.name=null;
        count++;

    }
    students(int id,String name)
    {
        this.id=id;
        this.name=name;
        count++;
    }
}

public class static1 {
    public static void main(String args[])
    {
students s1=new students();
students s2=new students(90,"sa");

System.out.println(students.count);
    }
}
