package stringsexamples;
import java.util.Scanner;
public class firstrepeating{
   public static void firstrep(String str) {
	   boolean visited[]=new boolean[256];
	   for(int i=0;i<str.length();i++) {
	      int count=0;
	      if(visited[str.charAt(i)]==true) {
		   continue;
	   }
	   for(int j=i+1;j<str.length();j++)
	   {
		   if(str.charAt(i)==str.charAt(j)) {
			   visited[str.charAt(j)]=true;
			   ++count;
		   }
	   }
	   if(count>1)
	   {
		   System.out.println(str.charAt(i));
		   return;
	   }
	   
	   
   }
   }
   public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   String str=sc.nextLine().toLowerCase();
	   firstrep(str);   
   }
}
