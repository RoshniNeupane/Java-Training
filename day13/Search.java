package jtc;
public class Search{
    public static int linearSearch(int[]arr, int searchKey){
        
        
        for(int i = 0; i < arr.length; i ++) {
            if(arr[i]==searchKey){
        
			// System.out.printf("Searchkey found in array at index %d",arr[i]);
            return i;
           
        }
           
        
        }
        return -1;
    }
    public static int binarySearch(int[]arr, int searchKey){     
        //Only sorted array are used in binary search
        int midValue=arr.length/2;
        System.out.println(midValue);
         
    }
}