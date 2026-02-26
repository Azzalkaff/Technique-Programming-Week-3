public class TestShape {
    public static void main(String[] args) {

        // Test Shape langsung — wajib ada
        System.out.println("=== Test Shape ===");
        Shape s1 = new Shape();
        System.out.println(s1);
        System.out.println("Color: " + s1.getColor());
        System.out.println("isFilled: " + s1.isFilled());
        s1.setColor("red");
        s1.setFilled(false);
        System.out.println("Setelah set: " + s1);

        Shape s2 = new Shape("blue", false);
        System.out.println(s2);

        // Test Circle
        System.out.println("\n=== Test Circle ===");
        Circle c = new Circle(5.0, "blue", true);
        System.out.println(c);
        System.out.println("Area: " + c.getArea());
        System.out.println("Perimeter: " + c.getPerimeter());

        // Test Rectangle
        System.out.println("\n=== Test Rectangle ===");
        Rectangular r = new Rectangular(4.0, 6.0);
        System.out.println(r);
        System.out.println("Area: " + r.getArea());
        System.out.println("Perimeter: " + r.getPerimeter());

        // Test Square
        System.out.println("\n=== Test Square ===");
        Square sq = new Square(3.0);
        System.out.println(sq);
        System.out.println("Area: " + sq.getArea());
        System.out.println("Perimeter: " + sq.getPerimeter());

        // Test setWidth Square — width dan length harus ikut sama
        sq.setWidth(10.0);
        System.out.println("Setelah setWidth(10): " + sq);
    }
}