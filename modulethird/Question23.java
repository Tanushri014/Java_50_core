
/*Q23

Write a method to check Prime number.

Use it to print all primes. */



package modulethird;

import java.util.Scanner;

public class Question23 {
 public static boolean isPrime(int n){
   
if(n<=1){
    return false;
}

for(int i=2;i*i<=n;i++){
   
    if(n%i==0){
        
        return false;
       
        
    }
    

}
return true;
   }
       public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
int num=sc.nextInt();


for(int i=2;i<=num;i++){
if(isPrime(i)){
    System.out.println(i);
}
}

    }
  
}
