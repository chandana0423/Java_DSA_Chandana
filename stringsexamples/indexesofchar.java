package stringsexamples;
import java.util.Scanner;
public class indexesofchar{
   public static void indexfind(String str,char ch)
   {    
	   
	   boolean found=false;
	   for(int i=0;i<str.length();i++) {
		   
		   if(str.charAt(i)==ch) {
			  found=true;
			  System.out.print(i+" ");
		   }
	   }
	   if(!found)
		   System.out.print(-1);
   }
   public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   String str=sc.nextLine().toLowerCase();
	   char ch=sc.nextLine().charAt(0);
	   indexfind(str,ch);   
   }
}

/*                                                 TO REMEMBER
  char ch=sc.nextLine()--> this will take the string as input also .but it takes the character in the  mentione dindex of charAt()..so to take the single character ,we 
   go with str.charAt(0);
 */