import java.util.Scanner;
class bill{
    public static void main(String [] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("----Checkout system----");
        System.out.println("Enter your item:");
        String item=sc.nextLine();
        System.out.println("Quantity:");
        int q=sc.nextInt();
        System.out.println("the item you have ordered is added to a cart");
        int price=299;
        int tot=q*price;
        System.out.println("pay rs:"+ tot);
        System.out.println("payment successful");
    }
}