/*Demonstrate constructor overloading. */

package modulefour;

public class Question28 {
    String name;
    Question28(){
        System.out.println("empty constructor");
    }
    Question28(String name){
        this.name=name;
        System.out.println(name);
    }
    public static void main(String[] args) {
        Question28 q=new Question28();
        Question28 q2=new Question28("amu");
    }
    //constructor are same as the class name 
    //they don t   have a return type 
    // they   can be parametarized or unparametarized .
}
