package stringsexamples;
import java.util.Scanner;
public class evenchar{
	public static void main(String[] args) {
			   Scanner sc=new Scanner(System.in);
			   String str=sc.nextLine();
			   String even="";
			   String odd="";
			   int n=str.length();
			  for(int i=0;i<n;i++)
			  {
				  if(i%2!=0)
				  {
					  odd+=str.charAt(i);
			     } 
				  else
				  {
					  even+=str.charAt(i);
					  }
		   }
			  System.out.println("even characters:->"+even);
			  System.out.println("odd characters:->"+odd);
		}
	}

