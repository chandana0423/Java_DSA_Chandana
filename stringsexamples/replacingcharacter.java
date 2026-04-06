package stringsexamples;
import java.util.Scanner;
import java.util.Arrays;
public class replacingcharacter {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		char ch=sc.next().charAt(0);
		char rep=sc.next().charAt(0);
		int i=0;
		for(char c:str.toCharArray())
		{
			if(str.charAt(i)==ch)
			{
				str=str.replace(ch,rep);
			}
			i++;	
		}
		System.out.println(str);
		
	}

}
