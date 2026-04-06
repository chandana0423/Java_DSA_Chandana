package java8;
@FunctionalInterface
public interface calculator{
    int calculate(int a,int b);
    default void showoperation() {
    	System.out.println("this is calculator operation");
    }
    
}
// class impl implements calculator{
//	public int  calculate(int a, int b)
//	{
//		
//		return a+b;
//	}
//	  
//}
//class demp extends impl
//{
//	@Override
//	public void showoperation() {
//		  System.out.println("calculator operations");
//	  }
//}
