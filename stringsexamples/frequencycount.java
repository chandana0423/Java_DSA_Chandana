package stringsexamples;
import java.util.Scanner;
public class frequencycount {
  public static void frequency(String str) {
	  boolean visited[]=new boolean[256];
	  for(int i=0;i<str.length();i++)
	  {
		  int count=1;
		  if(visited[str.charAt(i)]==true) {
			  continue;
		  }
		  
		 for(int j=i+1;j<str.length();j++) {
			if(str.charAt(i)==str.charAt(j))
			{
				visited[str.charAt(j)]=true;
				++count;
				
			}
        }
		System.out.println(str.charAt(i)+"->"+count);
  }
  }
  public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  String str=sc.nextLine();
	  System.out.println("character->count");
	  frequency(str);
	  
  }
}
