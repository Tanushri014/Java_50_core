package modulefive;
/**Q43

Nested try-catch example. */
public class Question43 {
    public static void main(String[] args) {
        try {

            System.out.println("Outer try block");

            try {
                int result = 10 / 0;
                System.out.println(result);
            }
            catch (ArithmeticException e) {
                System.out.println("Inner Catch: " + e);
            }

            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);

        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer Catch: " + e);
        }

        System.out.println("Program continues...");
    }

    
}
