package collections;
import java.
public class Employee implements Comparable<Employee>{

	int id;
	String name;
	Object obj;
public Employee(int id,String name)
{
	this.id=id;
	this.name=name;
}
public String toString() {
	return "ID:"+id +"Name:"+name);
}
//sort employee objects by id
@Override
public int compareTo(Employee e)
{
	return Integer.compare(this.id,e.id);
	}


}