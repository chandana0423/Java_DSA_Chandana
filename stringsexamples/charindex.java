package stringsexamples;
import java.util.Scanner;
public class charindex {

	public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			String str=sc.nextLine();
			System.out.println("enter the char");
			char c=sc.nextLine().charAt(0);
			for(int i=0;i<str.length();i++) {
			if(str.indexOf(c)!=-1)
				System.out.println(str.indexOf(c));
				

	}

}
