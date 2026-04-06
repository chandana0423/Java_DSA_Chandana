package stringsexamples;
import java.util.Scanner;
public class replacevowels {
  public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  String str=sc.nextLine().toLowerCase();
	  for(int i=0;i<str.length();i++) {
		  if("aeiou".indexOf(str.charAt(i))>=0)
				  {
			           str=str.replace(str.charAt(i),'*');
				  }
	  }
	  System.out.println(str);
  }
}
