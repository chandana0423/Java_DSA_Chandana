package streamapi;
import java.util.List;
import java.util.Arrays;
import java.util.stream.Collectors;

public class TerminalFunctionsDemo {
    /* Termainal functions are used to end the pipeline
     They trigger the execution of intermediate functions
     they return a result which can be value,collection or void
     */
	public static void main(String[] args) {
		//forEach()- to iterate the elements
		List<Integer>numbers=Arrays.asList(100,20,20,250,1,300,250);
		numbers.stream().forEach(n->System.out.println(n));
		
		//collect()-is a terminal operation used to convert  stream to collection
		List<Integer>numberlist=numbers.stream().filter(n->n%2!=0).collect(Collectors.toList());
		
		
		//count()-count the elements in a collection
		long oddnumcount=numbers.stream().filter(n->n%2!=0).count();
		System.out.println(oddnumcount);
		
		
		//reduce() A terminal operation is  used to combine all elements of stream into a single unit
		 int sum=List.of(1,2,3,4).stream().reduce(0,(a,b)->a+b);
		 int sum1=numbers.stream().reduce(0,(a,b)->a+b);
		 System.out.println(sum);
		 System.out.println(sum1);
		
		
		
		
		
	}
}
