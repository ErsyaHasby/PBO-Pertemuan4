public class Main {
    public static void main(String[] args) {
        // Memakai constructor default
        Circle c1 = new Circle();
        System.out.println(c1); // Circle[radius=1.0 color=red]

        // Memakai constructor dengan radius
        Circle c2 = new Circle(2.5);
        System.out.println(c2); // Circle[radius=2.5 color=red]

        // Memakai constructor dengan radius dan color
        Circle c3 = new Circle(5.0, "blue");
        System.out.println(c3); // Circle[radius=5.0 color=blue]

        // Uji getter & setter
        System.out.println("Warna c3 sebelum: " + c3.getColor());
        c3.setColor("green");
        System.out.println("Warna c3 sesudah: " + c3.getColor());

        // Cek area
        System.out.println("Luas c3: " + c3.getArea());
    }
}
