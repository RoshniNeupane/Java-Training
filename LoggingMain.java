class logging{
   static int a=5;
   static void logInfo(String msg){
    System.out.println(a);
        System.out.println("\033[1;32mINFO:\033[0m"+msg);
        //Static methods should not depend on non-static methods
    }
   static void logError(String msg){
        System.out.println("\033[1;31mERROR:\033[0m" +msg);
     }
}

public class LoggingMain {
    public static void main(String[]args){
        logging.logInfo("This is informational");
        logging log=new logging();
        logging.logError("This is informational");
    }
}
