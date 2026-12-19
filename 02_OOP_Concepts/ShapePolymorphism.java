interface Drawable {
    void draw();
}

abstract class Shape implements Drawable {
    abstract double area();
}

class Circle extends Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Circle with radius " + radius);
    }
}

class Rectangle extends Shape {
    private final double width, height;

    Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Rectangle " + width + "x" + height);
    }
}

public class ShapePolymorphism {
    public static void main(String[] args) {
        Shape[] shapes = {new Circle(3.0), new Rectangle(4.0, 5.0)};
        for (Shape s : shapes) {
            s.draw();
            System.out.printf("Area: %.2f%n", s.area());
        }
    }
}
