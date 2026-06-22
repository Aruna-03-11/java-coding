import java. util.Scanner;
class selectionsort{
    public static void main(String[] args) {
        {
            int temp;
            Scanner sc=new Scanner(System.in);
            int size=sc.nextInt();
            int[] arr=new int[size];
            for(int i=0;i<=arr.length-1;i++)
            {
                arr[i]=sc.nextInt();
            }
            for(int i=0;i<arr.length-1;i++)
            {
                for(int j=i+1;j<=arr.length-1;i++)
                {
                    if(arr[i]>arr[j])
                    {
                        temp=arr[i];
                        arr[i]=arr[j];
                        arr[j]=temp;
                    }
                    System.out.println(arr);
                }
            }
        }
    }
}