package modulesix;/*Q48

Create a HashMap

Student ID

↓

Student Object

Perform CRUD operations. */

import java.util.HashMap;

class Student {

    private int id;
    private String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{id=" + id + ", name='" + name + "'}";
    }
}
public class Question48 {
   public static void main(String[] args) {
      HashMap<Integer, Student> map = new HashMap<>();
      map.put(101, new Student(101, "Radha"));
map.put(102, new Student(102, "Neha"));
map.put(103, new Student(103, "Amit"));


System.out.println(map.get(102));

map.put(102, new Student(102, "Priya"));


map.remove(101);

for (Integer id : map.keySet()) {
    System.out.println(id + " -> " + map.get(id));
}
   }
}
