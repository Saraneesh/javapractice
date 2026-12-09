import java.util.Scanner;

public class wiproproblems {
    public static void main(String args[])
    {
        System.out.println("enter the size of the array");
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the array");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();

        }
        int count=0,c=1;
        for(int i=0;i<n;i++)
        {
        if(arr[i]==-1)
        {
            continue;
        }
        for(int j=i+1;j<n;j++)
        {
            if(arr[i]==arr[j])
            {
                arr[j]=-1;
                c++;
            }
           
        }

        count=count+(int)(c/2); 
        c=1;
        }
        System.out.println(count);
    }
}
