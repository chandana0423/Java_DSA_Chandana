package stringsexamples;
import java.util.Scanner;
public class substring {
public static int substrcheck(String str, String substr) {
	if(str.length()<substr.length())
	{
		System.out.println("string length should be greater than substring");
		return -1;
	}
	for(int i=0;i<=str.length()-substr.length();i++) {
		int j=0;
	for(j=0;j<substr.length();j++) {
			if(str.charAt(i+j)!=substr.charAt(j)) {
				break;
			}
         }
		if(j==substr.length())
		{
			return 1;
		}
	}
	return -1;
}
	
	
 public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 String str=sc.nextLine();
	 String substr=sc.nextLine();
	 System.out.println(substrcheck(str,substr)==-1?"not exists":"exists");
 }
}
