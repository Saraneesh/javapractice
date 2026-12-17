import java.util.Scanner;

public class Main{
public static void main(String[] args) {

    Scanner sc=new Scanner(System.in);
    int arr[]=new int[10];
    int count=0;
    for(int i=0;i<5;i++){
        arr[i]=sc.nextInt();
        count++;

    }
    for(int i=0;i<count;i++){
        System.out.print(arr[i]);
 
    }
    for(int i=0;i<10;i++)
    {
        System.out.print(arr[i]);

    }

}
}