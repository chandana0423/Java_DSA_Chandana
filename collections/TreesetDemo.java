import java.util.TreeSet;

jpackage collections;
public class TreesetDemo {
   public static void main(String[] args)
   {
	   TreeSet<Student2>students=new TreeSet<>(new IdComparator2());
	   students.add(new Student2(3,"Ravi"));
	   students.add(new Student2(1,"Amit"));
	   students.add(new Student2(2,"Sita"));
	   System.out.println(students);
   }
}
