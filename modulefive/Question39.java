
/*
Q39

Difference between

checked

unchecked

exceptions.

Checked Exception	Unchecked Exception
Checked at compile time	Occurs at runtime
Must be handled	Handling is optional
Subclass of Exception	Subclass of RuntimeException
Example: IOException	Example: ArithmeticException
*/package modulefive;

import java.io.FileReader;

//checked exceptions are the one which are checked at compile time like missing a file .the compiler forces us to handle them with either try catch or throws 
//unchecked exception are the one which occure due to problems at runtime 
//divide by zero file no tfound compiler  does not force us to  handle them 
public class Question39 {
    public static void main(String[] args) {
        
        //exception at compile time 
        // FileReader f=new FileReader("Q.txt");
try{
    FileReader f=new FileReader("Q.txt");
}catch(Exception e){
    System.out.println("Exception");
}




        //unchecked exeption at runtime 
        int a=9;
        int b=0;
        int c=a/b;
        System.out.println(c);

    }
    
}
