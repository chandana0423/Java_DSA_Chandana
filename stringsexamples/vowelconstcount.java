package stringsexamples;
import java.util.Scanner;
public class vowelconstcount {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	String s=sc.nextLine().toLowerCase();
	int vcount=0;
	int ccount=0;
	for(char ch:s.toCharArray())
	{
		if("aeiou".indexOf(ch)!=-1)
			 vcount++;
		else
			ccount++;
			
	}
	System.out.println(vcount);
	System.out.println(ccount);
}
}
