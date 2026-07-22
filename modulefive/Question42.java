package modulefive;

import java.util.Scanner;

/**Create your own custom exception.

Example

InvalidAgeException
 */

class InvalidAgeException extends Exception{
    InvalidAgeException(String msg){
        super(msg);
    }
}
public class Question42 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        try{
if(age<18){
    throw new InvalidAgeException("age must be above 18");
}
else{
    System.out.println("eligible");
}
        }catch(InvalidAgeException e){
            System.out.println("invalid");
        }
        sc.close();
    }
}
