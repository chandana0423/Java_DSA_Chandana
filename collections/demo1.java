package collections;
import java.util.Set;
import java.util.HashSet;
public class demo1 {
	public static void main(String[] args)
	{
		Set<Integer>set1=new HashSet<>();
		set1.add(1);
		set1.add(2);
		set1.add(3);
		
		
		Set<Integer>set2=new HashSet<>();
		set2.add(2);
		set2.add(3);
		set2.add(4);
		
		Set set3=new HashSet<>(set1);
		
		System.out.println(set3);
		set3.addAll(set2);
		System.out.println(set3);
		
		Set set4=new HashSet<>(set1);
		set4.retainAll(set2);
		
		System.out.println(set4);
		
		Set set5=new HashSet<>(set1);
		set5.retainAll(set2);
		
		System.out.println(set5);
		System.out.println(set2);
		
		
	}

}
