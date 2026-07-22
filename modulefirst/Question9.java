package modulefirst;

/*Q9

Check whether a number is palindrome. */

import java.util.Scanner;

public class Question9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int original_num=num;
        int reversed=0;
        while(num>0){
            int last_digit=num%10;
            reversed=(reversed*10)+(last_digit);
            num=num/10;


        }
        if(original_num==reversed){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}
