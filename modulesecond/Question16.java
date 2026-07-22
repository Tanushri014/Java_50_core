

/*Q16

Find GCD and LCM of two numbers.*/
//gcdor hcf gretest  common divisor or highest common factor 
//12,16
/**
 * 12=1,2,3,4,6,12
 * 16=1,2,4,16
 * gcd is 4 
 * 
 * 
 * lcm -least common multiple --tables of two  numbers 
 * 
 */



package modulesecond;
import java.util.Scanner;
public class Question16 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
       
        int gcd=0;
        int lcm=0;
        for(int i=1;i<Math.min(num2,num1);i++){
            if(num1%i==0 && num2 %i==0){
gcd=i;
            }
        }
lcm=(num1*num2)/gcd;
System.out.println("gsc is:"+gcd);
System.out.println("lcm is:"+lcm);

    }
}
