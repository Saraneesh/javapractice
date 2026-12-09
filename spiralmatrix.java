import java.util.Scanner;

public class spiralmatrix {
    
    public static void main(String args[])
    {
        System.out.println("Enter no. of rows and columns");
        int a,b;
        Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
        b=sc.nextInt();

        int [][] arr=new int[a][b];

        System.out.println("Enter the matrix");
        for(int i=0;i<a;i++)
        {
            for(int j=0;j<b;j++)
            {
              arr[i][j]=sc.nextInt();
            }
        }

        int h=b-1,temp;
        for(int i=0;i<a;i++)
        {
            for(int j=0;j<b;j++)
            {
                 temp=arr[i][j];
                 arr[i][j]=arr[j][h];
                 arr[j][h]=temp;
            }
            h--;
        }
         for(int i=0;i<a;i++)
        {
            for(int j=0;j<b;j++)
            {
              System.out.print(arr[i][j]+"  ");
            }
            System.out.println();
        }

        
    }



}
