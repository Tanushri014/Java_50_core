package modulefirst;

/*Write a program to calculate electricity bill using slabs.

Example:

0-100 units -> ₹5/unit
101-200 -> ₹7/unit
Above 200 -> ₹10/unit */

import java.util.Scanner;

public class Question6 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int units=sc.nextInt();
        if(units>=0 && units<=100){
            System.out.println("bill is:"+units*5);
        }
        else if(units>=101 && units<=200){
            System.out.println("bill is:"+units*7);
        }
        else{
            System.out.println("bill is:"+units*10);
        }
    }
    
}
