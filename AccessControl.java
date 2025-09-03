class Animal{
public String name;
public String type;
private String id;
//this is a method
public String getName() {
  return name;
    
}
//create another method
public String getType(){
  return type;
}
}
public class AccessControl{
    public static void main(String[]args){
        Animal cat=new Animal();
        cat.name="Cat";
        cat.type="Mammal";
        //cat.id="ros";
        Animal eagle=new Animal();
        eagle.type="Avian";
        System.out.println(cat.getName());
        System.out.println(cat.getType());
    }
    
     }
     //What is difference between javac and java
     //javac-compiler generates java bytecode
     //java-jvm(java virtual machine)executed+s java bytecode
     //Violating access control generates compile error.
    //  access modifiers:
    //  -public(default)
    //  -private (accessible only from its class)
    //  -protected(accessible within )
    