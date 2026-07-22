package modulefive;
/**Q41

Demonstrate

throw

throws */

/*Let's first understand the difference.

throw	                                    throws
Used to explicitly throw an exception   .	Declares that a method may throw an exception.
Used inside the method body.	            Used in the method signature.
Followed by an exception object.	        Followed by exception class names.
zz */
public class Question41 {
    public static void main(String[] args) {
        try{
            int result=divide(2, 0);
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());
        }
        
    }
    public static int  divide(int a,int b)throws ArithmeticException{
        if(b==0){throw new ArithmeticException("Cannot divide by zero");}
        
        return a/b;
    }
}
