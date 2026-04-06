package stringsexamples;
import java.util.Scanner;
public class removingcharacter {
     public static void remove(String str,char ch) {
    	 String result="";
    	 for(int i=0;i<str.length();i++) {
    		 if(str.charAt(i)!=ch) {
    			 result=result+str.charAt(i);
    		 }
    	 }
    	 System.out.print(result); 
     }
     public static void main(String[] args) {
    	 Scanner sc=new Scanner(System.in);
    	 String str=sc.nextLine();
    	 char ch=sc.nextLine().charAt(0);
    	 //String result="";
         System.out.println("After removing "+ch);
    	 remove(str,ch);
    	 
     }
}
