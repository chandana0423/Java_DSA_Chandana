package collections;
import java.util.Comparator;
public class IdComparator implements Comparator<Student> {
	public int compare(Student st1,Student st2)
	{
		return Integer.compare(st1.id,st2.id);
	}

}
