class logging{
    void logInfo(String msg){
        System.out.println("\033[1;32mINFO:\033[0m"+msg);
    }
    void logError(String msg){
        System.out.println("\033[1;31mERROR:\033[0m" +msg);
     }
}

public class Printmethod {
    // public static void main(){
   

    
    
  //Creating various method
 /*  Create various method to for logging
  logInfo("a=5") should print  */
    public static void logInfo(String msg){
        System.out.println("INFO:"+msg);
        
     }
    //  public static void main(String[]args){
    //     logInfo("Hello World!");
    //     logInfo("This is a second line");
    //  }
    

     public static void logError(String msg){
        System.out.println("Error:"+msg);
        System.out.println("\033[1;31mERROR:\033[0m" +msg);
     }
          
       public static void main(String[]args){
        logError("This is a second line");
        logError("Invalid input");
        logInfo("Hello World!");  
     }
  }


