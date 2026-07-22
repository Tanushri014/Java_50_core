package modulefirst;

/*Q3

Swap two numbers

Using third variable
Without third variable
Using XOR operator */

import java.util.Scanner;



public class Question3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        //using third variable 
        swap_using_the_third_variable(a,b);
        swap_without_third_variable(a,b);
        swap_using_xor(a, b);
    }
    public static void  swap_using_the_third_variable(int a,int b){
          System.out.printf("before swapping the values a is %d",a);
            System.out.printf("before swapping the values %d",b);
        int temp=a;
        a=b;
        b=temp;
      
        System.out.printf("after swapping the values  %d",a);
          System.out.printf("after swapping the values is %d",b);
    }

    public static void swap_without_third_variable(int a,int b){
         System.out.printf("before swapping the values a is %d",a);
            System.out.printf("before swapping the values %d",b);
            a=a+b;
        b=a-b;
        a=a-b;
         System.out.printf("after swapping the values  %d",a);
          System.out.printf("after swapping the values is %d",b);

    }


    public static void swap_using_xor(int a,int b){
         System.out.printf("before swapping the values a is %d",a);
            System.out.printf("before swapping the values %d",b);
a=a^b;
b=a^b;
a=a^b;
System.out.printf("after swapping the values  %d",a);
          System.out.printf("after swapping the values is %d",b);
    }
}
