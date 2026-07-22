/*Q31

Create an abstract class

Shape

↓

Circle

Rectangle

Triangle

Calculate area. */
package modulefour;



abstract class Shape{
    abstract void calculateArea();
}
//abstract class can have abstract methods as well as concreate methosd 
class Rectangle extends Shape {

    int length;
    int breadth;

    Rectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    void calculateArea() {
        System.out.println("Area = " + (length * breadth));
    }
}
class Triangle extends Shape {

 double base;
    double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    void calculateArea() {
        System.out.println("Area = " + 0.5*(base* height));
    }
}
class Circle extends Shape {

    int R;
  

    Circle(int r) {
        this.R= r;
        
    }

    @Override
    void calculateArea() {
        System.out.println("Area = " + 3.14*R*R);
    }
}


public class Question31 {
    public static void main(String[] args) {
        Rectangle r = new Rectangle(10, 5);
r.calculateArea();
//similary create objects for circle and triangle
    }
    
}
