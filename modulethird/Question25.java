package modulethird;

/*
Q25

Find whether a number is Perfect Number.*/
//a perfect umber is the one which is the sum of its perfect divisor except itself 

// 6 has a factors--1,2,3
//6=1+2+3
import java.util.Scanner;
public class Question25 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int number=sc.nextInt();

        int sum=0;
        for(int i=1;i<=number/2;i++){
if(number%i==0){
    sum+=i;
}
        }

        if(sum==number){
            System.out.println("Perfect  Number");
        }
        else{
            System.out.println("Not a perfect Number");
        }
    }
}
