package stringsexamples;
import java.util.Scanner;
class lengthcal {
	public static void main(String[] args) {
             Scanner sc=new Scanner(System.in);
             String str=sc.nextLine();
             int count=0;
             for(char ch:str.toCharArray())
             {
            	 ++count;
             } 
             System.out.println("length:"+count);
	} 
}
