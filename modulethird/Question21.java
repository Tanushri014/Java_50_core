/**Q21

Create methods for

Addition
Subtraction
Multiplication
Division

Explain method overloading. */



package modulethird;
import java.util.Scanner;
class Question21{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
int num1=sc.nextInt();
int num2=sc.nextInt();
add(num1,num2);
sub(num1,num2);
div(num1,num2);
multi(num1,num2);


    }
    
    public static void add(int num1,int num2){
        System.out.println(num1+num2);
    }
     public static void sub(int num1,int num2){
        System.out.println(num1-num2);
    }
     public static void div(int num1,int num2){
        System.out.println(num1/num2);
    }
     public static void multi(int num1,int num2){
        System.out.println(num1*num2);
    }
   // Method overloading means having multiple methods with the same name
// but different parameter lists (number, type, or order of parameters).
// Return type alone cannot overload a method.
}