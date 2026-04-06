package com.oops;
import java.util.Scanner;
public class constcount {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	    String str=sc.nextLine().toLowerCase();
	    int count=0;
	    for(char ch:str.toCharArray())
	    {
	    	if("aeiou".indexOf(ch)==-1)
	    		count++;
	    }
	    System.out.println("consonants count:"+count);

	}

}
