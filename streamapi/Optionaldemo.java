package streamapi;
import java.util.Optional;
public class Optionaldemo {
   public static void main(String[] args) {
	   String[] names=new String[4];
	   names[2]="Raj";
	   String name=names[2];
	  /* if(name!=null) {
		   System.out.println("name at index 2 :"+name);
	   }
	   else
		   System.out.println("no name at index 2");
   }*/
	   Optional<String>optname=Optional.ofNullable(names[2]);
	   optname.ifPresent(n->System.out.println("Name at indes 2:"+names[2]));
	   
	   
   Optional<String>optnameAt4=Optional.ofNullable(names[4]);
   String result=optnameAt4.orElse("Default value");
   System.out.println("Name at index 4"+result);
   
	   
}}
