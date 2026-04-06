package stringsexamples;
import java.util.Scanner;
public class togglecase{
   public static void casetoggling(String str) {
	   char[] arr=str.toCharArray();
	   for(int i=0;i<arr.length;i++)
	   {
		   int ascii=(int)str.charAt(i);
		   if(ascii>=97 && ascii<=122)
		   {
			   ascii=ascii-32;
			   arr[i]=(char)ascii;
		   }
		   else if(ascii>=65 && ascii<=90) {
			   ascii=ascii+32;
		       arr[i]=(char)ascii;
	   }
	   else {
		   continue;
	   }
}
	  for(int i=0;i<arr.length;i++)
	  {
		  System.out.print(arr[i]+" ");
	  }
}
   public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   String str=sc.nextLine();
	   casetoggling(str);
   }
}