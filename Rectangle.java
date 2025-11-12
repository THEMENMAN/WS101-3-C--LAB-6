class Rectangle {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double calculateArea() {
        return length * width;
    }
}

public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle(5.0, 3.0);
        Rectangle rect2 = new Rectangle(10.0, 4.5);

        System.out.println("Area of Rectangle 1: " + rect1.calculateArea());
        System.out.println("Area of Rectangle 2: " + rect2.calculateArea());
    }
}
