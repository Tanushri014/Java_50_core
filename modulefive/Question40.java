package modulefive;
/**Q40

Write program demonstrating

try

catch

finally
 */


/**try: Contains code that may throw an exception.
catch: Handles the exception.
finally: Executes regardless of whether an exception occurs. It is mainly used for cleanup activities such as closing files or database connections. */
import java.util.Scanner;
public class Question40 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int num1=sc.nextInt();
        int num2=sc.nextInt();
try{
    int c=num1/num2;
    System.out.println(c);
}
catch(ArithmeticException e){
System.out.println(e.getMessage());
}
finally{
System.out.println("demonstrated try-acatch");
}

    }
}
