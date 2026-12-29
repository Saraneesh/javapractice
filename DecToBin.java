public class DecToBin {
    public  static  void main(String [] args)
    {
        int n=102056;
        String binn="";
        while (n>0)
        {
            binn+=n%2;
            n=n/2;

        };
        for(int i=binn.length()-1;i>=0;i--)
    {
        System.out.print(binn.charAt(i));
    }}
}
