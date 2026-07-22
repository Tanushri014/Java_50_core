package modulefirst;

/*Q8

Reverse an integer.

Example

12345

Output

54321

Interview Follow-up:

What if the reversed number exceeds integer range? */

import java.util.Scanner;

public class Question8 {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int reversed=0;
        while(num>0){
            int last_digit=num%10;
            reversed=(reversed*10)+(last_digit);
            num=num/10;


        }
        System.out.println(reversed);
    }
}
