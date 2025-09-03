import java.util.Scanner;
public class Cube{
  public static int cube(int n) {
    return n*n*n;

  }

    public static void main(String[]args){
        Scanner input=new Scanner(System.in);
          int num=input.nextInt();
       // int num=3;

        System.out.printf("Cube is %d",cube(num));
    }
}