package collections;
import java.util.HashMap;
public class HashMapDemo {

	public static void main(String[] args) {
		HashMap<Integer,String> students=new HashMap<>(); //Entry
		students.put(101,"chandana");
		students.put(102,"Anand");
		students.put(103,"Ravi");
		
		//getting the value 
		System.out.println(students.get(102));
		
		//to get the size
		System.out.println("size of the HashMap");
		System.out.println(students.size());
		
		//if duplicate 101 it is not giving any error but it is not printing
	    students.put(101,"sai");
		System.out.println(students);
		
		
		//giving null value for key---only one null is acceptable in the key  
		students.put(null,"sahithi");
		students.put(null, "radha");
		
		System.out.println(students);
		
		//to get only keys ...keySet();
		System.out.println("only keys");
		System.out.println(students.keySet());
		
		/*As keys are unique we directly use keySet()...for getting values we need to use 
		Iterators or the loop to retrive it */
		System.out.println("only values");
		for(String value:students.values())
		{
			System.out.println(value);
			
		}
		
		
		
		//printing each entry
		/*System.out.println(students.entrySet());
		System.out.println();
		for(Entry<Integer,String>entry)*/
		/*
		System.out.println("removing all keys and values");
		
		/*
		students.clear();
		System.out.println(students);
		
		*/
		

	}

}
