package DSA;
import java.util.Scanner;
public class fibonancirecursion {
	public static void main(String[] args) {
	     Scanner sc=new Scanner(System.in);
	     System.out.println("how many numbers:");
	     int n=sc.nextInt();
	     fibo(n);
	}
	public static int fibo(int n)
	{
		if(n<=1)
		{
			return n;
		}
		int num1=0;
		int num2=1;
		System.out.print(num1+" ");
		System.out.print(num2+" ");
		for(int i=2;i<n;i++)
		{
			
		}
}
}
