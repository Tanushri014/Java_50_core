package modulefirst;

import java.util.Scanner;;
// Q4

// Given an integer, determine whether it is positive, negative or zero.

public class Question4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        if(num==0){
            System.out.println("zero");
        }
        else if(num>0){
            System.out.println("positive");
        }
        else{
            System.out.println("negative");
        }

    }
    
}
