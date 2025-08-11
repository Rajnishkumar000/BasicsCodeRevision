import java.util.*;
class Student { String name; int marks; Student(String n,int m){name=n;marks=m;} public String toString(){return name+":"+marks;} }
public class SortCustomObjects {
    public static void main(String[] args){
        List<Student> l = Arrays.asList(new Student("A",50), new Student("B",80));
        l.sort(Comparator.comparingInt(s->s.marks));
        System.out.println(l);
    }
}
