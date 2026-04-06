package collections;
import java.util.Comparator;
import java.util.Collections;
public class Student2 {
public class Student2 implements Comparator<Student2>{
	int id;
	String name;
	double marks;
	Student2(int id,String name,double marks)
	{
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	public  String toString()
	{
		return "ID:"+id +" Name:"+ name+" marks:"+ marks;
	}
	public int compareTo(Student2 s)
	{
		return Integer.compare(this.id,s.id);
	}
}

