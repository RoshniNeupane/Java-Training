import java.util.Scanner;
public class IntegerArray {
    public static void main(){
        Scanner keyboard=new Scanner(System.in);

        
        int arraySize=keyboard.nextInt();

        //Declare array
        int[]Arrayone=new int[arraySize];
        int sum=0;
        System.out.println("Enter any number"+arraySize);
        
        //loop to store data in array and calculate sum;
        for(int i=0;i<arraySize;i++){
            Arrayone[i]=keyboard.nextInt();
            sum=sum+Arrayone[i];
        }
        System.out.println("Sum is"+sum);
    }
}
