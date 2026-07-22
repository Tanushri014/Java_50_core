/*Implement inheritance.

Person

↓

Employee

↓

Manager */

package modulefour;
class Person{
    String name="person";
}
class Employee extends Person{
    int emp_id=4;

}

class Manager extends Employee{
    int manager_id=7;

}
public class  Question29 {
    public static void main(String[] args) {
        Manager m=new Manager();
        System.out.println(m.name);
        System.out.println(m.emp_id);
        System.out.println(m.manager_id);
    }
    
}
