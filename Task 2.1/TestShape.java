public class TestShape {
    public static void main(String[] args) {
        // Test Shape
        Shape s1 = new Shape();
        System.out.println(s1);
        Shape s2 = new Shape("blue", false);
        System.out.println(s2);

        // Test Circle
        Circle c1 = new Circle();
        System.out.println(c1);
        Circle c2 = new Circle(2.5, "red", false);
        System.out.println(c2);
        System.out.println("Circle area: " + c2.getArea());
        System.out.println("Circle perimeter: " + c2.getPerimeter());

        // Test Rectangle
        Rectangle r1 = new Rectangle();
        System.out.println(r1);
        Rectangle r2 = new Rectangle(2.0, 5.0, "yellow", true);
        System.out.println(r2);
        System.out.println("Rectangle area: " + r2.getArea());
        System.out.println("Rectangle perimeter: " + r2.getPerimeter());

        // Test Square
        Square sq1 = new Square();
        System.out.println(sq1);
        Square sq2 = new Square(4.0, "purple", true);
        System.out.println(sq2);
        sq2.setSide(6.0);
        System.out.println("After setSide(6): " + sq2);
    }
}
