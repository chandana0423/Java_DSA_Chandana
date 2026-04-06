package collections;
import java.util.ArrayList;
import java.util.Collections;
public class ArrayListDemo{
	public static void main(String[] args) {
     ArrayList<Integer> markslist=new ArrayList<>();
     markslist.add(100);
     markslist.add(200);
     markslist.add(30);
     markslist.add(-5);
     Collections.sort(markslist);
     System.out.println(markslist);
     
     Employee e1=new Employee(100,"Raj");
     ArrayList<Employee>employeelist=new ArrayList<>();
     employeelist.add(e1);
     employeelist.add(new Employee(101,"chandana"));
     employeelist.add(new Employee(102,"Anand"));
     
     Collections.sort(employeelist);
     System.out.println(employeelist);
     
     IdComparator idcomp = new IdComparator();
     System.out.println("Id Comparator usage");
     Collections.sort(employeelist, new IdComparator());
     
     System.out.println("Using name Comparator");
     Collections.sort(employeelist,new NameComparator());
     }
}
