class Car {
    String model;
    String color;

    void start() {
        System.out.println(model + " (" + color + ") has started.");
    }

    void stop() {
        System.out.println(model + " (" + color + ") has stopped.");
    }
}

public class CarProgram {
    public static void main(String[] args) {
        // Test 1
        System.out.println("Test 1:");
        Car car1 = new Car();
        car1.model = "Krishanth's Tesla Model 3";
        car1.color = "Red";
        car1.start();
        car1.stop();

        // Test 2
        System.out.println("Test 2:");
        Car car2 = new Car();
        car2.start();

        // Test 3
        System.out.println("Test 3:");
        Car car3 = new Car();
        car3.model = "Honda Civic CSE-D";
        car3.color = "Blue";
        car3.start();

        // Test 4
        System.out.println("Test 4:");
        Car c1 = new Car();
        c1.model = "BMW X5 2117";
        c1.color = "Black";
        Car c2 = new Car();
        c2.model = "Audi A4 0218";
        c2.color = "White";
        c1.start();
        c2.start();

        // Test 5
        System.out.println("Test 5:");
        Car car5 = new Car();
        car5.model = "Maruti Swift";
        car5.color = "Grey";
        car5.start();

        // Test 6
        System.out.println("Test 6:");
        Car car6 = new Car();
        car6.model = "Hyundai Creta";
        car6.color = "Silver";
        car6.stop();

        // Test 7
        System.out.println("Test 7:");
        Car car7 = new Car();
        car7.model = "Kia Seltos";
        car7.color = "Red";
        car7.start();
        car7.color = "Blue";
        car7.start();

        // Test 8
        System.out.println("Test 8:");
        Car car8 = new Car();
        car8.model = "";
        car8.color = "";
        car8.start();

        // Test 9
        System.out.println("Test 9:");
        Car car9 = new Car();
        car9.model = "Toyota Krishanth";
        car9.color = "White";
        car9.start();
        car9.start();

        // Test 10
        System.out.println("Test 10:");
        Car car10 = new Car();
        car10.model = "Ford Mustang";
        car10.color = "Black";
        car10.start();
        car10.stop();
        car10.start();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
