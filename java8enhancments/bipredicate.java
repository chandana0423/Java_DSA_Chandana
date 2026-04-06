package java8enhancments;
import java.util.Scanner;
import java.util.function.BiPredicate;
public class bipredicate {
	public static void main(String[] args) {
	/*
	  Scanner sc=new Scanner(System.in);
	  String str1=sc.nextLine();
	  String str2=sc.nextLine();
      BiPredicate<String,String> bipred=(s1,s2)->str1.charAt(0)==str2.charAt(0);
      System.out.println((bipred.test(str1,str2)?"same 0 index":"not same zero index")); 
      
      
      *                            if we use str1 and str2 in lambda expression also
                                 
           You already declared str1 and str2 outside, and then again used the same names as lambda parameters.
           This causes confusion and is not a good practice.
      
      */
		
	 BiPredicate<String,String>firstcharequals=(str1,str2)->str1.charAt(0)==str2.charAt(0);
     System.out.println((firstcharequals.test("chandana","Anand")?"same 0 index":"not same zero index"));
}}
