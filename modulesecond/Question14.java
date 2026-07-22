
/*Q14

Check whether a number is Prime.

Optimize the solution. */


package modulesecond;

import java.util.Scanner;

public class Question14 {
    public static void main(String[] args) {

        //take input from user
         Scanner sc=new Scanner(System.in);
int n=sc.nextInt();

if(n<=1){
    System.out.println("not prime");
}
boolean flag=true;
for(int i=2;i*i<=n;i++){
   
    if(n%i==0){
        
        flag=false;
        break;
        
    }

}
if(flag){
    System.out.println("prime");
}
else{
    System.out.println("not prime");
}
    }
}
