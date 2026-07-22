/*Q27

Difference between

this
super

Demonstrate using code. */

package modulefour;
class person{
    //parent class
    String name="radha";
}


class student extends person{
    String name="student";

    void display(){
        System.out.println(this.name);//refers to this class variable 
        System.out.println(super.name);//refers to the parent class variable 

    }
}
public class Question27 {
    public static void main(String[] args) {
       
    }
}
