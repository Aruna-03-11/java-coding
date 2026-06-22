
import java.util.Scanner;

class main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the data type you need 1 or 2 or 3 or 4");
        System.out.println("1.Integer 2.string 3.float 4.boolean" );
        int n=sc.nextInt();
        switch(n)
        {
            case 1:
                 int ip1=sc.nextInt();
                 System.out.println("your input is "+ip1);
                 break;
            
            case 2:
                String ip2=sc.nextLine();
                System.out.println("your input is "+ip2);
                break;
            
            case 3:
                float ip3=sc.nextFloat();
                System.out.println("your input is "+ip3);
            
            case 4:
                boolean ip4=sc.nextBoolean();
                System.out.println("your input is "+ip4);
            
        }
       
        }
        }
