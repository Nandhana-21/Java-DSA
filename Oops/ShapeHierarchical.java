package Oops;
class Shape {
    void display() {
        System.out.println("Area Calculation");
    }
}

class Circle extends Shape {
    double radius = 5;

    void area() {
        display();
        double a = 3.14 * radius * radius;
        System.out.println("Area of Circle: " + a);
    }
}

class Rectangle extends Shape {
    int length = 10;
    int breadth = 5;

    void area() {
        display();
        int a = length * breadth;
        System.out.println("Area of Rectangle: " + a);
    }
}

class ShapeHierarchical {
    public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        c.area();
        r.area();
    }
}
