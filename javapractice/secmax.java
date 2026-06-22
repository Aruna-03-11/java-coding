import java.util.Scanner;
class secmax{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<=arr.length-1;i++)
        {
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        int secmax=0;
        for(int i=1;i<=arr.length-1;i++)
        {
           if(arr[i]>max)
           {
            secmax=max;
            max=arr[i];
           }
        }
        System.out.println(secmax);
    }
}