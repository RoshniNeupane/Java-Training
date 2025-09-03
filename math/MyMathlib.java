package math;
public class MyMathlib {
   
  public static  long factorial(long num){
        long f=1;
        for(int i=1;i<=num;i++){
            f=f*i;
        }
         return f;
    }
  public static long abs(long num){
    return num<0? -num:num;
    }
    long pow(int base,int exp){
     return 0;
    }

}