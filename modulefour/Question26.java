/*Q26

Create a Student class.

Attributes

id
name
branch
cgpa

Create constructors and methods. */


package modulefour;
class Student{
    private int id;
    private String name;
    private String branch;
    private double cgpa;

   

    public Student(int id, String name, String branch, double cgpa) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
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

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }


}
public class Question26 {
    public static void main(String[] args) {
        Student st=new Student(1,"amu","ENTC",8.90);
        System.out.println(st.getBranch());
    }
}
