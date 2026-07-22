package modulesix;

import java.util.ArrayList;

/*Q45

Store Student objects in an ArrayList.

Print all students. */
class Student{
    private int id;
    private String name;
    Student(int id,String name){
        this.id=id;
        this.name=name;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
}
public class Question45 {
    public static void main(String[] args) {
        ArrayList <Student>aa=new ArrayList<>();
        Student st1=new Student(1,"radha");

        Student st2=new Student(2,"neha");

        aa.add(st1);
        aa.add(st2);
        for (Student student : aa) {
            System.out.println(student.getId()+" "+ student.getName());
            
        }
    }
}
/*Why do we use ArrayList<Student> instead of ArrayList<Object>?

Because generics provide type safety. Only Student objects can be stored, preventing accidental insertion of other object types.

How are objects stored in an ArrayList?

ArrayList stores references to objects, not the actual objects themselves. */
