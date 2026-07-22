package modulefirst;

/*Q10

Check whether a number is Armstrong. */

import java.util.Scanner;

public class Question10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();

int originalNum=num;
     
//length of number 
int digits=String.valueOf(num).length();

int sum=0;
while(num>0){
    int rem=num%10;
    sum+=Math.pow(rem,digits);
    num=num/10;
}
       
     if (sum == originalNum) {
            System.out.println(originalNum + " is an Armstrong number.");
        } else {
            System.out.println(originalNum + " is not an Armstrong number.");
        }
        
        sc.close(); 
    

    }
}
