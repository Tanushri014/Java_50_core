package modulefirst;

//         Q2

// Demonstrate implicit and explicit type casting with suitable examples.

// Interview Follow-up:

// Why is (int)10.9 allowed but (boolean)1 not allowed?



public class Question2 {
    public static void main(String[] args) {

        //implicit type casting means converting a smaller datat tyoe into larger one ...which can be easily done 
        //the data  from small container can easily firt into the larger container

int k=5;
System.out.println(k);
double conversion_of_int_to_double=k;
System.out.println(conversion_of_int_to_double);



//in explicit conversion the data is lost as we are converting the larger datatype into smaller one 

double b=8.9;
System.out.println(b);

int conversion_of_double_to_int=(int)b;
System.out.println(conversion_of_double_to_int);



// Why is (int)10.9 allowed but (boolean)1 not allo
// Java only allows numeric conversions between compatible numeric primitive types.

// boolean is not a numeric datatype.



    }
}
