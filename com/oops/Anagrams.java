package com.oops;

public class Anagrams {
	public static boolean anagcheck(String s,String t)
	{
		
		if(s.length()!=t.length())
			return false;
		//creating array of boxes
		   int[] arr=new int[26];
		   
		   for(int i=0;i<s.length();i++)
		   {
			   arr[s.charAt(i)-'a']++;
			   arr[t.charAt(i)-'a']--;
		   }
		   for(int count:arr)
		   {
			   if(count!=0)
				   return false;
		   }
		   return true;
		
	}
	public static void main(String[] args)
	{
		System.out.println(Anagrams.anagcheck("silent","listen"));
	}

}
