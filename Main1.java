import java.util.Scanner;

public class Main1 {
    public static void main(String args[])
    {
        Scanner  sc =new Scanner(System.in);
        System.out.print("Enter the size of the array");
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<n;i++)
        {
          sum+=arr[i];
        }
        System.out.println("sum is "+ sum);

    int first=0,second=0,temp;
    for(int i=0;i<n;i++)
        {
           if(second<arr[i])
            {
                second=arr[i];
            }
          if(first<second)
            {
                temp=first;
                first=second;
                second=first;

            }  
        }
        System.out.print(second);
    

    }
    }

