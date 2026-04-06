package stringsexamples;
import java.util.Scanner;
public class stringpalindrome {
	public static boolean palcheck(String str,char[] c,int len) {
	   for(int i=0;i<len/2;i++)
	   {
		   if(c[i]!=c[len-i-1])
		   {
			    return false;
		   }
	   }
	   return true;                                                 //return stops only that method execution
		
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	    String str=sc.nextLine();
	    int len=str.length();
	    char[] c=str.toCharArray();
	    System.out.println(palcheck(str,c,len));
	}

}

