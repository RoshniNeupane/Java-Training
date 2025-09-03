class Animal{
    String name;
}
class Car{
    String model;
}
public class ObjectNull{
    public static boolean isObjectNull(Object animal){
    //     if(animal==null){
    //         return true;
    //     }else{
    //         return false;
    //     }
    // }
    return animal==null;
    }


public static void main(String[]args){
//          Animal animal=null;
//   System.out.println(animal==null);
   Animal animal=new Animal();
   //isObjectNull(animal)->true
  System.out.println(isObjectNull(animal));
     Car car=new Car();
     System.out.println(isObjectNull(car));
  }
}