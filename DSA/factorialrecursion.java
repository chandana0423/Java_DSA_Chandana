package DSA;
import java.util.Scanner;
public class factorialrecursion {
     public static void main(String[] args)
     {
    	 Scanner sc=new Scanner(System.in);
    	 long n=sc.nextInt();
    	 System.out.println(fact(n));
    	 sc.close();
     }
     public  static long fact(long n)
     {
    	if(n==0 || n==1) {
   		 return 1;
    	}
    	return n*fact(n-1);
    	
     
     }
 }
