/*Q34

Explain

equals()

hashCode()

toString()

Override all three in Student class.*/

 package modulefour;

class student{
    int id;
    student(int id) {
        this.id = id;
    }


    @Override
    public String toString() {
        return "hello";
    }

    @Override
    public boolean equals(Object obj) {
      student st=(student)obj;

        return this.id==st.id;
    }

    @Override
    public int hashCode() {
        
        return id;
    }
    
    
}
public class Question34 {
    public static void main(String[] args) {
        student s=new student(8);
        System.out.println(s);
    }
}
