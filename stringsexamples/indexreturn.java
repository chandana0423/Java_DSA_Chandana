package stringsexamples;

public class indexreturn {
	public static void main(String[] args)
	{
		String str = "java";
		char[] ch = str.toCharArray();

		for(int i = 0; i < ch.length; i++)
		{
			if(ch[i] == 'a')
			{
				System.out.println(i);
			}
		}
	}
}