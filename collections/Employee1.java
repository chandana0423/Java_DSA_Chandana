package collections;
	public class Employee1{
		int id;
		String name;
		Object obj;
	public Employee1(int id,String name)
	{
		this.id=id;
		this.name=name;
	}
	public String toString() {
		return "ID:"+id +"Name:"+name);
	}
	//sort employee objects by id
	@Override
	public int compareTo(Employee1 e)
	{
		return Integer.compare(this.id,e.id);
		}


	}
