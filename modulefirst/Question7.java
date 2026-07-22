package modulefirst;

/*Q7

Find the largest among three numbers without using Math.max(). */

import java.util.Scanner;

public class Question7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int firstnum=sc.nextInt();
        int secondnum=sc.nextInt();
        int thirdnum=sc.nextInt();
        int max=0;
 if(firstnum>secondnum && firstnum>thirdnum){
    max=firstnum;
 }
 else if(secondnum >firstnum && secondnum>thirdnum){

    max=secondnum;
 }
 else{
    max=thirdnum;
 }

 System.out.println(max);
        
    }
}
