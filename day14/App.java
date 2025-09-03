import java.util.Scanner;
import jtc.Search;
// import jtc.Log;
public class App {
    
	public static void main(String[] args) {

        //binary search
		int[] data={1,2,3,4,24,234};
		//now get the middle value of array
		int searchKey=24;
	     int midIndex;
		 
	   int left_index=0;
	   int right_index=data.length-1;
		// public static int binarySearch(int[] arr, int searchKey) {
        //  midValue = data[data.length / 2];
	 	// System.out.printf("Mid-value is %d \n",midValue);
		
		//test whether midValue is our searchkey;
		  
		//   if(midValue==searchKey){
		// 	System.out.printf("%d Found at middle",searchKey);
		//   }else{
		// 	System.out.printf("%d not found at middle \n",searchKey);
		// 	if(searchKey<midValue){
		// 		midValue=

		// 		System.out.println("Searchkey is at left ");
		// 	}else{
		// 		System.out.println("Searchkey is at right side");
		// 	}
		//   }
		
            while(true){
				midIndex=(left_index+right_index)/2;
				// Log.info("Searching at "+midIndex);
				if(data[midIndex]==searchKey){
					System.out.printf("%d is found at index %d \n",searchKey,midIndex);
					break;

				}else if(searchKey>data[midIndex]){

		             left_index=midIndex+1;
				}else{
					right_index=midIndex-1;
				}
			}
                   


        // Scanner input=new Scanner(System.in);
		// //use linearSearch (int[]arr,int searchKey);
		// int[]data={1,2,3,4,-10,24,0,234};
		// int searchKey=24;
		// // int Search.linearSearch(data,24);
		// int indexOfFoundElement=Search.linearSearch(data,searchKey);
		// if(indexOfFoundElement==-1){
		// 	//actually not found
		// 	System.out.printf("%d not found in data \n",searchKey);

		// }else{
		// 	System.out.printf("%d found at index %d \t",searchKey,indexOfFoundElement);
		// }
         
		// int[] arr = {10, 27, 32, 40, 60, 79, 110, 150, 164, 
		// 168, 179, 193, 235, 237, 277, 281, 313, 326, 330, 
		// 334, 346, 351, 378, 381, 386, 386, 388, 400, 402,
		// 423, 423, 423, 423, 431, 432, 445, 448, 456, 462,
		// 467, 490, 499, 500, 528, 551, 560, 572, 576, 579,
		// 581, 596, 602, 607, 615, 618, 618, 621, 654, 659,
		// 660, 664, 680, 685, 690, 692, 709, 710, 716, 734,
		// 734, 738, 742, 750, 750, 751, 802, 818, 831, 832,
		// 845, 850, 863, 872, 873, 876, 881, 881, 884, 887,
		// 894, 900, 918, 945, 951, 959, 963, 964, 987, 995};
	
        //Get a number from user and check if it is in the array
		// System.out.print("Enter a number to search:");
		//  int searchKey=input.nextInt();
		// // int found = Search.linearSearch(arr, searchKey);
        // // if (found==-1){
		// // 	System.out.println("Not found");
		// // }else{
		// // 	System.out.printf("Found at index %d",found);
		// // }
		// int []smallArray={1,4,5,8,10,12};
		//  Search.binarySearch(smallArray,searchKey);
	}
}
