package pw3_solution;

abstract class Shape {
    public abstract double area();
    public abstract double perimeter();
}

class Rectangle extends Shape {
    private double length;
    private double width;

 Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
   public double area() {
        return length * width;
    }

public double perimeter() {
   return 2 * (length + width);
    }
}

class Circle extends Shape {
    private double radius;

  public Circle(double radius) {
        this.radius = radius;
    }

 public double area() {
     return Math.PI * radius * radius;
    }

 
  public double perimeter() {
        return 2 * Math.PI * radius;
    }
}

 class TestShape {
  public static void main(String[] args) {
    Shape rect = new Rectangle(5, 3);
    Shape circ = new Circle(4);

    System.out.println("Rectangle - Area: " + rect.area());
    System.out.println("Rectangle - Perimeter: " + rect.perimeter());
    System.out.println("Circle - Area: " + circ.area());
    System.out.println("Circle - Perimeter: " + circ.perimeter());
    }
}
