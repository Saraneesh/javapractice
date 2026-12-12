import java.util.Scanner;
import java.math.*;
public class chatproblem1 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int[] arr=new int[5];
        int total=0,average,P=0;
        System.out.println("Enter the 5 subject marks");
        for(int i=0;i<5;i++)
        {
            arr[i]=sc.nextInt();
            total+=arr[i];
            if(arr[i]<35)
            {
                P=1;
            }

            
        }
        average=total/5;
        System.out.println("Total"+total);
        System.out.println("Avg"+average);
        if(average>90)
        {
            System.out.println("A");
        }

        else if(average>80)
        {
            System.out.println("B");

        }
        else if(average>70)
        {
            System.out.println("C");
        }
        else
        {
            System.out.println("D");
        }

        if(P==0)
            System.out.println("Pass");
        else
            System.out.println("fail");
     
        
    }
}
