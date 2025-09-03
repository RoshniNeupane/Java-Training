public class Sum{
     public static  int sum(int[]a){
        int s=0;
            for(int i=0;i<a.length;i++){
             s=s+i;
        }    
         return s;
     }
    public static void main(String[]args){
       // int sum=0;
        int[] a={1,2,3,4,5,6,7,8,9};
        
        System.out.println(sum(a));
        
    }
}