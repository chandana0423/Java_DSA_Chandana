package java8enhancments;

public class Studentforconsumer {
     private String name;
     private int marks;
     public  Studentforconsumer(String name,int marks) {
    	 super();
    	 this.name=name;
    	 this.marks=marks;
     }
     public int getmarks() {
    	 return marks;
     }
     public void setmarks(int marks) {
    	 this.marks=marks;
     }
     public String getname() {
    	 return name;
     }
     public void setname(String name) {
    	 this.name=name;
     }
     @Override
     public String toString()
     {
    	 return "student[name=" +name+ ","student[marks=" +marks"
     }
     
}

