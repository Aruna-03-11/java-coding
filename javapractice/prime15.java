public class prime15 {
    public static void main(String[] args)
    {
        int count;
        for(int i=2;i<=15;i++)
        {
            count=2;
            for(int j=2;j<i/2;j++)
            {
                if(i%j==0)
                   count++;
            }
           if(count!=2)
               System.out.println("Not p");
            else{
                System.out.println(i);           }        }
    }
}
