class Vehicle {
    String vehicleType = "Four Wheeler";

    void display() {
        System.out.println("Vehicle Type: " + vehicleType);
    }
}

class Car extends Vehicle {
    String model = "Sedan";
    String company = "Toyota";

    @Override
    void display() {
        super.display();
        System.out.println("Model: " + model);
        System.out.println("Company: " + company);
    }
}

public class VehicleDemo {
    public static void main(String[] args) {
        Car c = new Car();
        c.display();
    }
}