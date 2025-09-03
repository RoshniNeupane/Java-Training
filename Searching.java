//Searching in array
  //types of searching
  //-linear searching
  /*check all elements of an array
  -binary searching
  *needs a sorted array
  *check only few elements
  *faster than linear search */
  import java.util.Scanner;
public class Searching 
{
    public static void main (String[]args)
    {
      
    int[] numbers=new int[10];
    numbers[0]=5;
    numbers[1]=5;
    numbers[2]=11;
    numbers[3]=2;
    numbers[4]=1;
    numbers[5]=5;
    numbers[6]=8;
    numbers[7]=13;
    numbers[8]=23;
    numbers[9]=5;
    //boolean found=false;
    //System.out.println("Enter a number to serach");
   // Scanner keyboard=new Scanner(System.in);
    int searchValue=0;
    int count=0;
    //now,check if a number,for example,7 is in array 
    for(int i=0;i<10;i++){
        if(numbers[i]==searchValue){
            count++;
        //when it executes 
        // found=true;
        }
            
         
        } 
        System.out.printf("%d is found  %d times",searchValue,count); // if(found==false){
      // System.out.printf("%d not found in array",searchValue);
    
        
            //if we know if-block didnt execute
            //then print"Not found"
            //if found==true;we know if-block is executed;
}
} 