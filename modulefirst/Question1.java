package modulefirst;

// Q1

// Write a program to display all primitive data types in Java along with their size, minimum value and maximum value.
class Question1{
    //CHAR,SHORT,BYTE,LONG,DOUBLE,FLOAT,INTEGER,BOOLEAN
    public static void main(String[] args) {
        System.out.println("type short"+2);
        System.out.println(Short.SIZE);
        System.out.println(Short.MAX_VALUE);
        System.out.println(Short.MIN_VALUE);

        System.out.println("type byte"+1);
        System.out.println(Byte.SIZE);
        System.out.println(Byte.MAX_VALUE);
        System.out.println(Byte.MIN_VALUE);

        System.out.println("type integer:"+5);
        System.out.println(Integer.SIZE);
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);

        System.out.println("type float"+5.9f);
        System.out.println(Float.SIZE);
        System.out.println(Float.MAX_VALUE);
        System.out.println(Float.MIN_VALUE);


        System.out.println("type double"+5.45);
        System.out.println(Double.SIZE);
        System.out.println(Double.MAX_VALUE);
        System.out.println(Double.MIN_VALUE);

       //no in built method to find a size of boolean 

        System.out.println("type char k");
        System.out.println(Character.SIZE);
        System.out.println(Character.MAX_VALUE);
        System.out.println(Character.MIN_VALUE);
        //simmilar for long 
    //    boolean size is JVM dependent (commonly 1 byte internally, but not guaranteed by Java specification).
    }

}