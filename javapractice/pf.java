import java.util.Scanner;

class pf{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Start");
        int start=sc.nextInt();
         System.out.println("limit");
        int limit=sc.nextInt();
         System.out.println("target");
         int target=sc.nextInt();
        int count=0; 
        for(int i=start;i<=limit;i++)
        {
            for(int j=1;j<=limit;j++)
            {
                if((i%j==0)&&(j==target))
                {
                   count++;
                }
            }
        }       
        System.out.println(count);

    }
}
