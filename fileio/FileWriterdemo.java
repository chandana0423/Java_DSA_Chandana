package fileio;
import java.io.IOException;
import java.io.File;
import java.io.FileWriter;
public class FileWriterdemo {
  public static void main(String[] args)  throws IOException{
	   File f=new File("iostream.txt");
	   f.createNewFile();
	   
	   FileWriter write=new FileWriter(f);
	   
	   
	   FileWriter writer=new FileWriter("iostreams.txt");
	   writer.write("India is my country");
	   writer.write("\nI love my country");
	   
	   //to read the data
	   writer.flush();
  }
}
