import java.util.Scanner;

public class Multiplication{
    public static void main(String[]args){
        // Task
        // get a number from keyboard
        // prints its multiplication table
        //is number *i==i

        
      
        Scanner keyboard=new Scanner(System.in);  //remember this line
        //this line takes an integer from keyboard and saves it to a number variable
        int num=keyboard.nextInt();
       String name="Multiplication table :";
       // System.out.println(name);
       // int num=7;
        for(int i=1;i<=10;i++){
            // System.out.println(num+"*"+i+"="+num*i);

              System.out.printf("%d x %d= %d \n",num,i,num*i);   //java le c le jasto printf pani ligxa 

             //+ does concat jodne kaam garxa

             }
        //  String fullname="Roshni "+"Neupane";
        //  System.out.println(fullname);
        //  System.out.println("Greetings! "+fullname);
       }
     }
