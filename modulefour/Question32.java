/*Q32

Implement interface.

Vehicle

↓

Bike

Car */


package modulefour;
 interface Vehicle{
    void drive();
 }

 class Bike implements Vehicle{
    public void drive(){
        System.out.println("i am bike");
    }
 }

 class Car implements Vehicle{
    public void drive(){
        System.out.println("i am car");
    }
 }
public class Question32 {
    public static void main(String[] args) {
        Vehicle c=new Car();
        c.drive();
        Vehicle b=new Bike();
        b.drive();
    }
    
}
