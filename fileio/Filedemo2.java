package fileio;
import java.io.File;
import java.io.IOException;
public class Filedemo2 {
   public static void main(String[] args) throws IOException {
	   File dir=new File("mynotes");
	   if(!dir.exists())
	   {
		   if(dir.mkdir())
		   {
			   System.out.println("directory created:"+dir.getAbsolutePath());
		   }
		   else {
			   System.out.println("failed to create the directory");
		   }
	   }
	   else {
		   System.out.println("directory already exists");
	   }
	   //creating file objects
	   File file1=new File(dir,"File1.txt");
	   File file2=new File(dir,"File2.txt");
	   File file3=new File(dir,"File3.txt");
	   File file4=new File(dir,"File4.txt");
	   
	   //creating files
	   System.out.println("file1.txt created:"+file1.createNewFile());
	   System.out.println("file2.txt created:"+file2.createNewFile());
	   System.out.println("file3.txt created:"+file3.createNewFile());
	   System.out.println("file4.txt created:"+file4.createNewFile());
	   
	 
	   
	   //adding file to directory (my notes)..give that directory reference to file constructor
	   //if file is present then it will give true and file is not present it will give true;
	   
	   
	   //to get the filenames
	   String[] filenames=dir.list();
	   if(filenames==null|| filenames.length==0)
		   System.out.println("Directory is empty");
	   else {
		   System.out.println("Contents of Directory");
	       for(String name:filenames)
	       {
	    	   System.out.println(name);
	       }
	   }
	   
	   
	   
	   
	   //to write some da	``
	   
   }
}
