package stringsexamples;

public class palindromestring {
	public static void main(String[] args)
	{
		String s="madam";
		int left=0;
		int right=s.length()-1;
		while(left<right)
		{
			if(s.charAt(left)==s.charAt(right))
			{
				left++;
				right--;
			}
			else
			{
				System.out.println("Not a Palindrome");
				break;
			}
			
			
		}
		System.out.println("its palindrome");

}
}
