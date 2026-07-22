
/*Q30

Method Overloading vs Method Overriding.

Write code for both. */

package modulefour;


class Demo{
    //method  overloading--same name but different nuber of parameters 
    public void add(int a ,int b){
        System.out.println(a+b);
    }
    public int add(int a,int b,int c){
        return a+b+c;
    }
    public void dance(){
        System.out.println("dancing");
    }

}
class child extends Demo{
    @Override
    public void dance(){
        System.out.println("child is dancing ");
    }
}
//method overloading is done in same class but method overiding is done is parent child class .
public class Question30 {
    public static void main(String[] args) {
        child c=new child();
        c.dance();

    }

}
