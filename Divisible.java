import java.math.*;

public class Divisible{
    static boolean number(int num){
        if((num%3==0) && (num%7==0))
        return true;

        else
        return false;
    }


    static String reverseString(String str){
          String str1= "";
        for(int i= str.length()-1; i>=0; i--){
            int c= str.charAt(i);

            str1= str1+ str.charAt(i);
        }
        return str1;
    }


    static int reversedInt(int num, int rev){

        if(num==0)
        return rev;

        else
        {
            rev= rev*10 + num%10;   
            return reversedInt(num/10, rev);
        }
    }


    static float squareRoot(int num){
        for(int i=1; i<=num; i++){
            if(i*i==num)
            return i;
        }
        return 0;
    }


    

    public static void main(String[] args){

        System.out.println(reverseString("Roshni"));
       System.out.println(number(21));
       System.out.println(reversedInt(123, 0));
       System.out.println(squareRoot(4));
        
    }
}