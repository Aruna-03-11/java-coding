import java.util.Scanner;
class freq{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<=arr.length-1;i++)
        {
          arr[i]=sc.nextInt();
        }
     
      fre(arr);
           
        public static void fre(int[] arr)
          {
             int count=0;
            for(int i=0;i<=arr.length-1;i++){
                if(i+1<arr.length&&arr[i]==arr[i+1])
                {
                    count++;
                }
                else {
                    System.out.printf("element % occurs % times",arr[i],count);
                    count=1;
                }
            }

        }
                  
              }
          }
        

