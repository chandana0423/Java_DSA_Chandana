package stringsexamples;
import java.util.Scanner;
public class concatenation {
   public static void main(String[] args)
   {
	   Scanner sc=new Scanner(System.in);
	   /*String str1=sc.nextLine();
	   String str2=sc.nextLine();
	   System.out.println(str1+str2);
	   */
	   /*more optimized--but in this only the first entered is concatenated with second string...if we want
	    to concatenate the second with the first string it is not possible */
	   System.out.println(sc.nextLine().concat(sc.nextLine()));
   }
}
