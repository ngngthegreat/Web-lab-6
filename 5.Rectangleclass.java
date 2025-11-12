class Rectangle {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double calculateArea() {
        return length * width;
    }

    public void display() {
        System.out.println("Length: " + length + ", Width: " + width + ", Area: " + calculateArea());
    }
}

public class RectangleTest {
    public static void main(String[] args) {
        Rectangle rect1 = new Rectangle(6.5, 4.0);
        Rectangle rect2 = new Rectangle(10, 3.5);

        System.out.println("Rectangle Details:");
        rect1.display();
        rect2.display();
    }
}
