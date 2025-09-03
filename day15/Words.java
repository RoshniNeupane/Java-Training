
public class Words{
       public static int wordCount(String sentence){
    int count =1;
    char lastChar=sentence.charAt(0);
     for(int i=0;i<sentence.length();i++){
   if(sentence.charAt(i)==' ' && lastChar!=' '){
      count++;
   }
   lastChar=sentence.charAt(i);
     }
    return count;
}

    public static void main(String[]args){
        int s=wordCount("Hello  I  am  Roshni Neupane");
       System.out.println(s);
    }

}
