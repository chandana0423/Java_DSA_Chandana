package collections;
import java.util.ArrayList;
import java.util.Collections;
public class marksarraylist {
    public static void main(String[] args)
    {
    	ArrayList<Student>al=new ArrayList<>();
    	Student st1=new Student(103,"Ravi",85.5);
    	Student st2=new Student(105,"Kiran",70.5);
        Student st3=new Student(102,"Balu",88.0);

        al.add(st1);
        al.add(st2);
        al.add(st3);
        
        System.out.println("before sorting");
        System.out.print(al);
        System.out.println();
        System.out.println("using id comparator");
        Collections.sort(al,new IdComparator());
        System.out.println(al);
        }
    }
