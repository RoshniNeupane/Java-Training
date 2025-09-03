import java.util.Scanner;
public class Sum{
    public static void main(String[]args){
        int sum[]=new int[10];
        Scanner input=new Scanner(System.in);
        // System.out.println("Enter first number:");
        // int num1=input.nextInt();
        // System.out.println("Enter next number");
        // int num2=input.nextInt();
        // int num3=input.nextInt();
        // int num4=input.nextInt();
        // int num5=input.nextInt();
        //int sum=0;
        //array declare
        int s=0;
        for(int i=0;i<10;i++){
            System.out.println("enter a number:");
            sum[i]=input.nextInt();
           
        }
        //for storing array
        for(int i=0;i<10;i++){
            
              s=s+sum[i];
            System.out.println("sum of number is:"+s);
        }

        // int sum=keyboard.nextInt;
        // for(int i=0;i<10;i++){
        // int num=input.nextInt();  //euta number ligne
        //    sum++;
        //    System.out.println("sum is"+sum);
        // }
    }
}