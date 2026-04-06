package com.oops;
public class reversestring2p {
	public static void main(String[] args)
	{
	String str="chandana";
	char[] alp=str.toCharArray();
	int left=0;
	int right=alp.length-1;
	while(left<right)
	{
	  char temp=alp[left];
	  alp[left]=alp[right];
	  alp[right]=temp;
	  left++;
	  right--;   
	}
	for(char c:alp)
	{
		System.out.print(c);

}
	}
}
