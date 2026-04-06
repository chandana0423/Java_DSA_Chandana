package stringsexamples;
import java.util.Scanner;
public class anagramccheck {
   public static boolean anagcheck(String str1,String str2){
	   //str1 sorting
	   char arr1[]=str1.toCharArray();
	   for(int i=0;i<str1.length();i++)
	   {
		   for(int j=0;j<str1.length();j++) {
			    if(arr1[i]<arr1[j]) {
			    	char ch=arr1[i];
			    	arr1[i]=arr1[j];
			    	arr1[j]=ch;
			    }
		   }
		   }
	   for(int i=0;i<str1.length();i++) {
		   System.out.print(arr1[i]+" ");
	   } 
	   System.out.println();
	   
	   //str2 sorting
	   char arr2[]=str2.toCharArray();
	   for(int i=0;i<str2.length();i++){
		   for(int j=0;j<str2.length();j++) {
			   if(arr2[i]<arr2[j]) {
				   char ch=arr2[i];
				   arr2[i]=arr2[j];
				   arr2[j]=ch;
			   }
		   }}
	   for(int i=0;i<str2.length();i++) {
		   System.out.print(arr2[i]+" ");
	   }
	   System.out.println();
	   for(int i=0;i<str1.length();i++)
	   {
		  if(arr1[i]!=arr2[i]) {
			  return false;
		  }
	   }
	   return true;
	   
   }
				   
  public static void main(String[] args) {
	   Scanner sc=new Scanner(System.in);
	   String str1=sc.nextLine();
	   String str2=sc.nextLine();
	   System.out.println(anagcheck(str1,str2)?"anagram":"not anagram");
	   
   }
}
	   
	   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		   
		  
