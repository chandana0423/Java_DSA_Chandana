package stringsexamples;
import java.util.Scanner;
public class Digits {
	public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("enter the string:");
	  String str=sc.nextLine();
	  int len=str.length();
	  int count=0;
	  for(int i=0;i<len;i++)
	  {
		  if((Character.isDigit(str.charAt(i)))==true)
		  {
			  count++;
		  }
	}
	System.out.println(count);

}
}
