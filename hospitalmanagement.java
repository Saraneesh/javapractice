import java.util.Scanner;

class hospital{
    int PatientID;
    String PatientName;
    int Age;

        hospital(int PatientID,String PatientName,int Age)
        {
            this.PatientID=PatientID;
            this.PatientName=PatientName;
            this.Age=Age;
        }
    void display()
    {
    
    }

    int calculatebill()
    {
        return 0;
    }
    }
class inpatient extends hospital{
    int nodays;
    int roomcharge;

        inpatient(int PatientID,String PatientName,int Age,int nodays,int roomcharge)
    {
        super(PatientID, PatientName, Age);
        this.roomcharge=roomcharge;
        this.nodays=nodays;
    }
    void display(){
        System.out.println("Patient ID "+this.PatientID);
        System.out.println("PatientName "+this.PatientName);
        System.out.println("Age "+this.Age);
        System.out.println("Nodays "+this.nodays);
        System.out.println("Roomcharge "+this.roomcharge);
          
    }
    int calculatebill()
    {
       return this.nodays*this.roomcharge;
    }
}

class outpatient extends hospital{
    int fee;
    int medfee;
    outpatient(int PatientID,String PatientName,int Age,int fee,int medfee)
    {
    super(PatientID, PatientName, Age);
    this.fee=fee;
    this.medfee=medfee;
    }

    void display(){
        System.out.println("Patient ID "+this.PatientID);
        System.out.println("PatientName "+this.PatientName);
        System.out.println("Age "+this.Age);
        System.out.println("Nodays "+this.fee);
        System.out.println("Roomcharge "+this.medfee);
       
      }
    int calculatebill()
    {
        return this.fee+this.medfee;
    }
}

public class hospitalmanagement {

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        hospital [] hos=new hospital[100];
        int count=0,id=1000;
        while(true){
            System.err.println("Enter the choice");
            System.err.println("1. Register an In-Patient.\n" + //
                                "2. Register an Out-Patient.\n" + //
                                "3. Display all registered patients.\n" + //
                                "4. Search for a patient using Patient ID.\n" + //
                                "5. Calculate the total bill of a particular patient.\n" + //
                                "6. Display the patient with the highest bill.\n" + //
                                "7. Display the total number of patients.\n" + //
                                "8. Display the total hospital revenue.\n" + //
                                "9. Exit the application.");
            int n=sc.nextInt();
            sc.nextLine();
            switch (n) {
                case 1:
                    {
                    System.out.println("Enter the name: ");
                    String name=sc.nextLine();
                    System.out.println("Enter the age: ");
                    int age=sc.nextInt();
                    if(age<0&& age>120)
                    {
                        System.out.println("Enter again: ");
                        age=sc.nextInt();
                    }
                    System.out.println("Number of days admitted: ");
                    int no=sc.nextInt();
                    System.out.println("Room charge per day: ");
                    int v=sc.nextInt();
                    int p=id++;
                    hos[count++]=new inpatient(id, name, age, no, v);
                    System.out.println("Yours Id is "+(id-1));
                    break;
                    }
                case 2:
                    {
                    System.out.println("Enter the name: ");
                    String name=sc.nextLine();
                    System.out.println("Enter the age: ");
                    int age=sc.nextInt();
                    System.out.println("Doctor fee : ");
                    int no=sc.nextInt();
                    System.out.println("medicine charge : ");
                    int v=sc.nextInt();
                    int p=id++;
                    hos[count++]=new outpatient(id, name, age, no, v);
                      System.out.println("Yours Id is "+(id-1));
                    break;
                    }
                case 3:
                    {
                        System.out.println("Registered patients: ");
                        for(int i=0;i<count;i++)
                        {
                            System.out.println(hos[i].PatientName);
                        }
                    break;
                    }
                case 4:
                    {
                        System.out.println("Enter the  ID to search: ");
                        int m=sc.nextInt();
                        for(int i=0;i<count;i++)
                        {
                            if(hos[i].PatientID==m){
                                hos[i].display();
                                break;
                            }
                        }
                        break;
                    }
                case 5:
                    {
                        System.out.println("Enter the  ID : ");
                        int m=sc.nextInt();
                        for(int i=0;i<count;i++)
                        {
                            if(hos[i].PatientID==m){
                                System.out.println("total Bill is "+hos[i].calculatebill());
                                break;
                            }
                        }
                        break;
                    }
                case 6:
                    {
                        int high=0;
                        int p=0;
                        for(int i=0;i<count;i++)
                        {
                            if(high<hos[i].calculatebill())
                            {
                                high=hos[i].calculatebill();
                                p=i;
                            }
                        }
                        System.out.println("The highest bill person is: "+hos[p].PatientName);
                        break;
                    }
                    case 7:
                        {
                            System.out.println("Total no. of patients is : "+count);
                            break;
                        }
                    case 8:
                        {
                            long total=0;
                            for(int i=0;i<count;i++)
                            {
                                total+=hos[i].calculatebill();
                            }
                            System.out.println("Total revenue is "+total);
                            break;
                        }
                    case 9:
                        {
                            return;
                        }

                default:
                    break;
            }
            sc.nextLine();
        }
    }
}
