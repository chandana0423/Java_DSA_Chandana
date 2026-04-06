package stringsexamples;
import java.util.Scanner;
public class palindrome {
public static void  main(String[] args)
{
	Scanner sc=new Scanner(System.in);
	String s="chandana";
	String rev=palcheck(s);
	if(s.equals(rev))
		System.out.println("its palindrome");
	else
		System.out.println("its not palindrome");
	
	
}
public static String  palcheck(String s)
{
	String rev="";
	for(int i=s.length()-1;i>=0;i--)
	{
		rev=rev+s.charAt(i);
		
	}
	return rev;

}
	
}
