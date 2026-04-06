package com.oops;
import java.lang.Strings;
public class Stringex{
	public static void main(String[] args)
	{
	   	String str1="Capgemini";
	   	String str2="capgemini";
	   	String str3="CAPGEMINI";
	   	String str4="  Kolla Chandana  ";
	   	String str5="java,python,c";
	   	
	   	
	   	System.out.println(str1.charAt(0));
	   	System.out.println(str1.length());
	   	System.out.println(str1.charAt(8));
	   	
	   	
	   	System.out.println(str1.codePointAt(0));
	   	System.out.println(str1.codePointBefore(1));
	   	System.out.println(str1.codePointCount(1,4));
		System.out.println(str1.offsetByCodePoints(1,4));
	   	
	   	
	   	System.out.println(str1.compareTo(str2));
	   	System.out.println(str1.concat("india"));
	   	System.out.println(str1.contains("mini"));
	   	System.out.println(str1.startsWith("cap"));
	   	System.out.println(str1.endsWith("mini"));
	   	System.out.println(str1.indexOf("ni"));
	   	System.out.println(str1.indexOf('i',3));
	   	System.out.println(str1.lastIndexOf('i'));
	   	
	   	
	   	System.out.println(str1.contentEquals(str2));
	   	System.out.println(str1.equals(str2));
	   	System.out.println(str1.equalsIgnoreCase(str3));
	   	
	   	
	   	
	   	System.out.println(str1.toUpperCase());
	   	System.out.println(str3.toLowerCase());
	   	
	   	
	   	System.out.println(str4.trim());
	   	System.out.println(str4.strip());
	   	System.out.println(str4.stripLeading());
	   	System.out.println(str4.stripTrailing());
	   	
	   	//for both string and char replacement we use replace() only
	   	System.out.println(str1.replace('C','s'));
	   	System.out.println(str1.replace("mini","tech"));
	   	System.out.println(str1.replaceFirst("i","x"));
	   	System.out.println(str1.replaceAll("ni","x"));
	   	
	   	System.out.println(str1.substring(3));
	   	System.out.println(str1.substring(2,5));
	   	System.out.println(str1.subSequence(2,5));
	   	
	   
	   	//validation
	    System.out.println(str1.isEmpty());
	    System.out.println(str1.isBlank());
	    System.out.println(str1.matches("[A-Z a-z]+"));
	    
	    
	    
	    
	    
	    
	   	}
}
