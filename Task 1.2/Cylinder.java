/**
 * The Cylinder class models a cylinder, which is a Circle with a height.
 */
public class Cylinder extends Circle { // Save as "Cylinder.java"
    private double height; // private variable

    // Constructor with default color, radius and height
    public Cylinder() {
        super();          // call superclass no-arg constructor Circle()
        height = 1.0;
    }

    // Constructor with default radius, color but given height
    public Cylinder(double height) {
        super();          // call superclass no-arg constructor Circle()
        this.height = height;
    }

    // Constructor with default color, but given radius and height
    public Cylinder(double radius, double height) {
        super(radius);    // call superclass constructor Circle(r)
        this.height = height;
    }

    // Constructor with given radius, height, and color
    public Cylinder(double radius, double height, String color) {
        super(radius, color); // call superclass constructor Circle(r, c)
        this.height = height;
    }

    // A public method for retrieving the height
    public double getHeight() {
        return height;
    }

    // Override the getArea() method to compute surface area of cylinder
    @Override
    public double getArea() {
        double baseArea = super.getArea(); // use Circle's getArea()
        double circumference = 2 * Math.PI * getRadius();
        return 2 * baseArea + circumference * height;
    }

    // A public method for computing the volume of cylinder
    // use superclass method getArea() to get the base area
    public double getVolume() {
        return super.getArea() * height; // must call super.getArea()
    }
}
