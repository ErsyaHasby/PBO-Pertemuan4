public class Cylinder extends Circle {
    private double height;

    public Cylinder() {
        super();  // panggil constructor Circle()
        this.height = 1.0;
    }

    public Cylinder(double height) {
        super();  // default radius dan color dari Circle
        this.height = height;
    }

    public Cylinder(double radius, double height) {
        super(radius);  // panggil constructor Circle(radius)
        this.height = height;
    }

    public Cylinder(double radius, double height, String color) {
        super(radius, color);  // panggil constructor Circle(radius, color)
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public double getVolume() {
        return super.getArea() * height; // area dari Circle × height
    }

    @Override
    public String toString() {
        // override untuk menampilkan info lebih lengkap
        return "Cylinder: subclass of " + super.toString()
                + " height=" + height;
    }
}
