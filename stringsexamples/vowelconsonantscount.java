package stringsexamples;
import java.util.Scanner;
public class vowelconsonantscount {
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		String str=s.nextLine();
		int[] result=alphacount(str);
		System.out.println("vowel count"+result[0]);
		System.out.println("consonant count:"+result[1]);
		System.out.println("Digit count:"+result[2]);
		System.out.println("special character count"+result[3]);
	}
	public static int[] alphacount(	String str) {
		int vcount=0;
		int ccount=0;
		int digitcount=0;
		int specialcharcount=0;
		for(int i=0;i<str.length();i++)
		{
			if("aeiou".indexOf(str.charAt(i))!=-1)
					++vcount;
			else if((str.charAt(i)>'A' && str.charAt(i)<='Z') || (str.charAt(i)>='a'  && str.charAt(i)<='z'))
				   ++ccount;
			else if(str.charAt(i)>='0' && str.charAt(i)<='9')
				++digitcount;
			else
				 ++specialcharcount;
		}
		return new int[] {vcount,ccount,digitcount,specialcharcount};
		
	}

}
