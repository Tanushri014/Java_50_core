/*Q12

Find factorial of a number.

Do both

Iterative
Recursive */



package modulesecond;

import java.util.Scanner;

public class Question12 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int fact=1;
        for(int i=num;i>1;i--){
            fact=fact*i;
        }
        System.out.println(fact);

        int result=factorial(num);
        System.out.println(result);
    }

    public static int factorial(int num){
        if(num==1||num==1){
            return 1;
        }
        return num*factorial(num-1);
    }
}
