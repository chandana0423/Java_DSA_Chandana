package stringsexamples;
import java.util.Scanner;
public class reverse{
public static void main(String[] args){
	
	    Scanner sc=new Scanner(System.in);
	    String str=sc.nextLine();
	    char[]c =str.toCharArray();
	    System.out.println("before reverse:");
	    for(char ch:c)
	    {
	    	System.out.print(ch+" ");
	    }
	   System.out.println();
	   System.out.println("After reverse");
	   System.out.println(reversestr(str,c));
	   
}
public  static  String reversestr(String str,char[] c){
{
    int len=str.length();
	for(int i=0;i<len/2;i++)
	{
		char temp=c[i];
		c[i]=c[len-i-1];
		c[len-i-1]=temp;
	}
	/*
	      if we want to return array as string then we can use new String(arrayname) right..
	      it internally joins the characters in the array and makes itas astring
	 */
	return new String(c);
}
}
}
