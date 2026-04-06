package collections;
import java.util.TreeMap;
public class Treemap{
	public static void main(String[] args)
	{
		TreeMap<Student3,String>studentmapping=new TreeMap();
		studentmapping.put(new Student3(101,"Ravi"),"java");
		studentmapping.put(new Student3(102,"radha"),"python");
		studentmapping.put(new Student3(103,"venkat"),"c+");
		studentmapping.put(new Student3(100,"sai"),"sql");
		
		System.out.println(studentmapping);
		
	}

}
