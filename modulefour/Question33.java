/*Q33

Multiple inheritance using interfaces. */
//not allowed in java if the classes have same method name the n it creates ambuiguty which method to call 
//therfore the multiple inheritance with the help of classes is not supported but supported with interfaces .
package modulefour;
interface father{
    void dance();
}

interface mother{
void dance();
}
class child implements mother ,father{
    public void dance(){
        System.out.println("fahter ");
    }
}
public class Question33 {
    public static void main(String[] args) {
        child c=new child();
        c.dance();
    }
}
