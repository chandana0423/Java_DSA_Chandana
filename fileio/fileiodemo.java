package fileio;
import java.io.File;
import java.io.IOException;
public class fileiodemo{
	public static void main(String[] args)throws IOException {
		File file=new File("JFS-51");
		//exists()-to  check file is present or not
		System.out.println(file.exists());
		
		//create a new file mentioned in file constructor
		file.createNewFile();
		System.out.println(file.exists()); //file is created so giving true
		
		
		File dir=new File("mydirectory");
	    dir.mkdir();
	    
	    System.out.println(file.isFile());            //true
	    System.out.println(dir.isDirectory());        //true
	    
	}
}