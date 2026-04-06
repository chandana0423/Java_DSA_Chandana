package stringsexamples;
import java.util.Scanner;
public class substr {
  public static void main(String[] args)
  {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("enter string");
	  String str=sc.nextLine();
	  System.out.println("enter sub string to check");
	  String substr=sc.nextLine();
	  if(str.indexOf(substr)==-1)
	  {
		  System.out.println(" not found");
	  }
	  else
		  System.out.println("found");
		 
		  
  }
}
