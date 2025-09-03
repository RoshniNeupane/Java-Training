import java.util.Scanner;


public class MultidimensionalArray {
    public static void main(String[]args){
   Scanner input=new Scanner(System.in);
   System.out.printf("Enter # of coliumn");
   int n=input.nextInt();
   System.out.print("Enter no of column:");
   int m=input.nextInt();
   int [][]arrA=new int[n][m];
   int [][]arrB=new int[n][m];
   int [][]arrC=new int[n][m];
   
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            arrA[i][j]=input.nextInt();
        }
      }
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            arrB[i][j]=input.nextInt();
        }
      }
      //to calculate sum
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
            arrC[i][j]=arrA[i][j]+arrB[i][j];
        }
      }
            System.out.printf("Sum of matrices");
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                   System.out.printf("%d \t",arrC[i][j]);
              }
    }
    }
}

        // int [][] arr={{2,5,-4},{7,-9,-1}};
        // for(int i=0;i<arr.length;i++){
        //    // System.out.printf("size of sub-array %d=%d \n",i,arr[i].length);
        //     for(int j=0;j<3;j++){
        //     System.out.printf("%d \t",arr[i][j]);
        //     }
        //     System.out.println("\n");
          
        // // }
        // // for(int i=0;i<arr.length;i++){
        // //     System.out.printf("%d",arr[][]);
//         Scanner input=new Scanner(System.in);
//         System.out.println("Enter row  of matrix");
//         int n=input.nextInt();
//         System.out.println("ENter column of matrix");
//         int m=input.nextInt();
//         System.out.println("Enter elements of matrix");
//         int[][] arr=new int[n][m];
//        for(int i=0;i<n;i++){
//         for(int j=0;j<m;j++){
//             arr[i][j]=input.nextInt();
           
//         }
//         }
//         System.out.println("Enter row  of matrix");
//         int a=input.nextInt();
//         System.out.println("ENter column of matrix");
//         int b=input.nextInt();
//         System.out.println("Enter elements of matrix");
//         int[][] ar=new int[n][m];
//        for(int i=0;i<a;i++){
//         for(int j=0;j<b;j++){
//             ar[i][j]=input.nextInt();
           
//         }
//         }
//         //Scanner input=new Scanner(System.in);
//         System.out.println("Enter row  of matrix");
//          n=input.nextInt();
//         System.out.println("ENter column of matrix");
//          m=input.nextInt();
//         System.out.println("Enter elements of matrix");
//         int[][] b=new int[n][m];
//        for(int i=0;i<n;i++){
//         for(int j=0;j<m;j++){
//             b[i][j]=input.nextInt();
           
//         }
//         }
//        // Scanner input=new Scanner(System.in);
//         System.out.println("Enter row  of matrix");
//          n=input.nextInt();
//         System.out.println("ENter column of matrix");
//          m=input.nextInt();
//         System.out.println("Enter elements of matrix");
//         int[][] sum=new int[n][m];
//        for(int i=0;i<n;i++){
//         for(int j=0;j<m;j++){
//             arr[i][j]=input.nextInt();
           
//         }
//         }
//         // for(int i=0;i<n;i++){
//         //     for(int j=0;j<m;j++){
//         //         System.out.printf("%d \t",arr[i][j]);
//         //     }
//         //     System.out.println();
//         // }
//     //    int sum[][]=0;
//     //    for(int i=0;i<n;i++){
//     //     for(int j=0;j<m;j++){
//     //         sum[][]=sum[][]+arr[i][j]+ar[i][j];

//     //     }
//     //     System.out.printf("%d",sum);     
//     //   }
       

//         // }
//     }
//  }
