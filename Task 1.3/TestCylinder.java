public class TestCylinder {
    public static void main(String[] args) {
        Cylinder c1 = new Cylinder();
        System.out.println(c1.toString()); // explicit call
        System.out.println(c1);            // implicit call

        Cylinder c2 = new Cylinder(2.0, 10.0, "green");
        System.out.println(c2);            // implicit call
    }
}
