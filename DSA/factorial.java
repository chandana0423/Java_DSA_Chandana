package DSA;
import java.util.Scanner;
public class factorial {
	
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		long n=sc.nextInt();
		System.out.println(fact(n));
	}
   public static long fact(long n)
   {
	   long value=1;
	   for(int i=1;i<=n;i++)
	   {
		   value=value*i;
	   }
	   return value;
   }
   
}
