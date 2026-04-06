package collections;
import java.util.Comparator;
import java.util.Collections;
public class Student implements Comparator<Student>{
	int id;
	String name;
	double marks;
	Student(int id,String name,double marks)
	{
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	public  String toString()
	{
		return "ID:"+id +" Name:"+ name+" marks:"+ marks;
	}
	public int compare(Student st1,Student st2)
	{
		return Integer.compare(st1.id,st2.id);
	}

}
