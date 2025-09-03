import java.util.Scanner;
public class Factorial {
    public static void main(String[]args){
        //create an input object
        System.out.println("Enter a element");
        Scanner keyboard=new Scanner(System.in);
           //get an integer from user
           int n=keyboard.nextInt();
           if( n<0){
            System.out.println("factorial is undefined");
           }else{
           //initialize a product variable to store
           //Multiplied result
           
           int fact=1;

           //now calculate the product using loop
           for(int i=1;i<=n;i++)
           fact= fact*i;
           //notice "fact=fact*i";accumulatez the multiplication result 
           //display the result
           System.out.println("factorial ="+fact);
           
                
    }
}
}