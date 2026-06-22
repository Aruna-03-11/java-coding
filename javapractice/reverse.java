import java.util.Scanner;
class reverse{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<=arr.length-1;i++)
        {
            arr[i]=sc.nextInt();
        }
        
      int left=0,right=arr.length-1;
      while(left<right)
      {
        int temp=arr[left];
        arr[left]=arr[right];
        arr[right]=temp;
        left++;
        right--;
      }
      for(int i=0;i<=arr.length-1;i++){
      System.out.print(arr[i]);
    }
}
}