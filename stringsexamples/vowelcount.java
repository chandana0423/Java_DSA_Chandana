package stringsexamples;
import java.util.Scanner;
public class vowelcount {
   public static void main(String[] args)
   {
	   Scanner s=new Scanner(System.in);
	   String str=s.nextLine().toLowerCase();
	   int count=0;
	   for(char ch:str.toCharArray())
	   {
		   if("aeiou".indexOf(ch)!=-1)
			   count++;
	   }
	   System.out.println("vowel count:"+count);
	   
	   
   }
}
