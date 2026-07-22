package moduleseven;
/*Q49

Write lambda expressions for

Addition
Even/Odd
String Length */


/*A lambda expression is a short way to implement a functional interface (an interface with only one abstract method). */

interface EvenOdd {
    boolean check(int n);
}
interface Addition {
    int add(int a, int b);
}
interface StringLength {
    int length(String str);
}
public class Question49 {
    public static void main(String[] args) {
        Addition add = (a, b) -> a + b;

System.out.println(add.add(10, 20));

EvenOdd eo = n -> n % 2 == 0;

System.out.println(eo.check(10));
System.out.println(eo.check(7));

StringLength sl = str -> str.length();
        System.out.println("Length = " + sl.length("Java"));
    }
}
/*Why can lambda expressions be used only with functional interfaces?

Because a lambda expression provides the implementation of one abstract method. If an interface had multiple abstract methods, Java wouldn't know which one the lambda is implementing. */