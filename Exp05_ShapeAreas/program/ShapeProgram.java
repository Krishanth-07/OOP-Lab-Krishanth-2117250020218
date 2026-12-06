import java.util.Scanner;

class Shape {
    double area() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }
}

public class ShapeProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius, length and width: ");
        double radius = sc.nextDouble();
        double length = sc.nextDouble();
        double width = sc.nextDouble();

        Shape c = new Circle(radius);
        Shape r = new Rectangle(length, width);

        System.out.println("Area of Circle = " + c.area());
        System.out.println("Area of Rectangle = " + r.area());

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
