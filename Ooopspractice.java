
abstract class Vehicle {
    private String brand;   

   
    public Vehicle(String brand) {
        this.brand = brand;
    }

    
    public String getBrand() {
        return brand;
    }

    
    public abstract void start();
}


class Car extends Vehicle {

    public Car(String brand) {
        super(brand);
    }

    // Method Overriding (Polymorphism)
    @Override
    public void start() {
        System.out.println(getBrand() + " Car starts with key ignition");
    }
}

class Bike extends Vehicle {

    public Bike(String brand) {
        super(brand);
    }

    // Method Overriding (Polymorphism)
    @Override
    public void start() {
        System.out.println(getBrand() + " Bike starts with kick/start button");
    }
}

// Main class
public class Ooopspractice {
    public static void main(String[] args) {

        Vehicle v1 = new Car("BMW");
        Vehicle v2 = new Bike("Yamaha");

       
        v1.start();
        v2.start();
    }
}