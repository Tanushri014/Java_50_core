package modulefirst;



/*Q5

Write a program to check whether a given year is a leap year. */


import java.util.Scanner;

class Question5{
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        int year=sc.nextInt();
        if(year%400==0){
            System.out.println("leap year");
        }
        else if(year%100==0){
            System.out.println("nOT LEAP");
        }
    else if(year%4==0){
        System.out.println("leap");
    }
else{
    System.out.println("not leap");
}
    }
}