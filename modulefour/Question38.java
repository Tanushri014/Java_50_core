/**Q38

Runtime Polymorphism example using Bank
//method overriding 
Bank

↓

SBI

ICICI

HDFC */
package modulefour;

class Bank {
    void getRateOfInterest() {
        System.out.println("Rate of Interest");
    }
}

class SBI extends Bank {
    @Override
    void getRateOfInterest() {
        System.out.println("SBI: 6.5%");
    }
}

class ICICI extends Bank {
    @Override
    void getRateOfInterest() {
        System.out.println("ICICI: 7%");
    }
}

class HDFC extends Bank {
    @Override
    void getRateOfInterest() {
        System.out.println("HDFC: 6.8%");
    }
}

public class Question38 {
    public static void main(String[] args) {

        Bank b;

        b = new SBI();
        b.getRateOfInterest();

        b = new ICICI();
        b.getRateOfInterest();

        b = new HDFC();
        b.getRateOfInterest();
    }
}