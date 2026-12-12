import java.util.Scanner;

public class chatproblem2 {

    static int largest(int[] arr)
    {
        int largest=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>largest)
            {
                largest=arr[i];
            }
            
        }
        return largest;
    }
       static int smallest(int[] arr)
    {
        int small=arr[0];
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<small)
            {
                small=arr[i];
            }
            
        }
        return small;
    }
    static int secondlarge(int[] arr)
    {
    int lar=largest(arr);
    int secondlarge=smallest(arr);
    for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=lar)
            {
                if(secondlarge<arr[i])
                {
                    secondlarge=arr[i];

                }
            }
        }    
        return secondlarge;
    }
    static int evensum(int []arr)
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%2==0)
            {
                sum+=arr[i];
            }
        }
        return sum;
    }
      static int oddsum(int []arr)
    {
        int sum=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]%2!=0)
            {
                sum+=arr[i];
            }
        }
        return sum;
    }
    static int dublicate(int[] arr)
    {
        int count=0;
        for(int i=0;i<arr.length;i++)
        {
            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i]==arr[j])
                    count++;
            }
        }
        return count;
    }
static void reverse(int [] arr)
{
    int p=arr.length-1;
    for(int i=0;i<arr.length/2;i++)
    {
        int temp=arr[i];
        arr[i]=arr[p];
        arr[p]=temp;
        p--;
    }
   for(int i=0;i<arr.length;i++)
   {
    System.out.print(arr[i]+" ");
   }
}

    
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("N");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Largest :"+largest(arr));
        System.out.println("Smallest :"+smallest(arr));
        System.out.println("second largest :"+secondlarge(arr));
        System.out.println("Even Sum: "+evensum(arr));
        System.out.println("Odd sum:"+oddsum(arr));
        System.out.println("Duplicate count: "+dublicate(arr));
        System.out.print("Reverse: ");
        reverse(arr);



    }
}
