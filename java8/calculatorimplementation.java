package java8;
public class calculatorimplementation{ 
	/*implements calculator {
   public int  calculate(int a,int b) {
	   return a+b;
   } */
   
	public static void main(String[] args) {
		//demp d=new demp();
		
		calculator calculatesum=(x,y)->x+y;
		System.out.println(calculatesum.calculate(20,30));
		calculatesum.showoperation();
		
		calculator calculatesubract=(x,y)->x-y;
		System.out.println(calculatesubract.calculate(10,20));
		calculatesubract.showoperation();
		
		calculator calculateproduct=(x,y)->x*y;
		System.out.println(calculateproduct.calculate(2,5));
		
		calculator calculatequotient=(x,y)->x/y;
		System.out.println(calculatequotient.calculate(4,2));
		//d.showoperation();
	}

}
