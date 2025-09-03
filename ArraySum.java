public class ArraySum {
    public static void main(String[]args){
        
        int arr[]={1,2,3,4,5};
        int large=arr[0],small=arr[0];
        //float sum=0;
        //float avg=0;
        //finding sum of an array.
    //     for(int i=0;i<5;i++){
    //         sum=sum+arr[i];
    //        avg=sum/2;
             
    //     }
    //     System.out.printf("Sum is %d",sum);
    //   System.out.printf("Average of an array is %f",avg);
    //for finding largest and smallest element of an array.
    for(int i=0;i<5;i++){
       if(arr[i]>large){
        large=arr[i];
       }
      

    } System.out.printf("Largest element is %d \t",large);
    //finding smallest element of an array
    for(int i=0;i<5;i++){
        if(arr[i]<small){
            small=arr[i];

        }
    }
    System.out.printf("Smallest element is %d \t",small);
    //finding range of a number
    int range=large-small;
    System.out.printf("Range is %d",range);
 //finding the nearest element of an array for given number.
 
        //int[] arr = { -3, 20, 34, 4, 5, -10, 15, 22, -44, 50 };

        int size = arr.length;
        for (int i = 0; i < size; i++) {
            int n = 14;
            int diff = arr[i] - n;
            // System.out.printf("%d\n", arr[i] - n);
            System.out.printf(" arr[%d](%d) - %d=%d\n", i, arr[i], n, diff);
        }

    }

}
//find the absolute value of a number.

   
    


    //finding the modal value of an array.
    

