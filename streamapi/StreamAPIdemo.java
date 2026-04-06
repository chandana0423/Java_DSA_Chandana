package streamapi;
import java.util.List;
import java.util.stream.Collectors;
import java.util.Arrays;

public class StreamAPIdemo{
    public static void main(String[] args) {
    	//create a collection
    	List<Integer>numberList=Arrays.asList(1,2,3,4,5,6);
    	//created stream 
    	//numberList.stream();
    	numberList.stream().filter(n->n%2==0).forEach(n->System.out.println(n));
    	
    	System.out.println();
    	List<String>nameslist=Arrays.asList("Ali","Raj","Bose","sravan","Catherine");
    	List<String>filteredList=nameslist.stream().filter(s->s.length()>3).collect(Collectors.toList());
    	
    	//printing
    	for(String name:filteredList) {
    		System.out.println(name);
    	}
    }
}
