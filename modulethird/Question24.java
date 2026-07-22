// Q24

// Create your own implementation of Math.pow().

// Don't use Math library.


package modulethird;

import java.util.Scanner;

public class Question24 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
int num=sc.nextInt();
int power=sc.nextInt();
calculate_power(num,power);
    }

    public static void calculate_power(int number,int power){
        int ans=1;
        for(int i=1;i<=power;i++){
            ans=ans*number;
        }
        System.out.println(ans);
    }
}
