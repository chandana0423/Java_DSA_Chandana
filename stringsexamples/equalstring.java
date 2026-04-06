package stringsexamples;
import java.util.Scanner;
public class equalstring {
 public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 String str1=sc.nextLine();
	 String str2=sc.nextLine();
	 int len1=str1.length();
	 int len2=str2.length();
	 stringcheck(str1,str2,len1,len2);	  
 }
 public static void stringcheck(String str1,String str2,int len1,int len2)
 {
	 if(len1!=len2) {
		 System.out.println("not equal");
	     return;
	 }
	 for(int i=0;i<len1;i++)
	 {
		 if(str1.charAt(i)!=str2.charAt(i)) {
			 System.out.println("Not equal");
			 return;
		 }	 
	 }
	 System.out.println("equal");
		 
 }
}
