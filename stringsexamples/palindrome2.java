package stringsexamples;
public class palindrome2 {
	public static boolean ispalindrome(String s)
	{
		int left=0;
		int right=s.length()-1;
		while(left<right)
		{
			if(!Character.isLetterOrDigit(s.charAt(left)))
			{
				left++;
			}
			else if(!Character.isLetterOrDigit(s.charAt(right)))
			{
				right--;
			}
			else {
				if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right)))
				{
					return false;
				}
				right--;
				left++;
			}
	}
	
		return true;
	}
      public static void main(String[] args)
      {
    	  String s="A man,a plan,a canal:Panama";
    	  System.out.println(palindrome2.ispalindrome(s)); 
   }
}
