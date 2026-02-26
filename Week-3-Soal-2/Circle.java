public class Circle extends Shape {
    private double radius;

    // Constructor 1: default semua
    public Circle() {
        super();          // panggil Shape() → color=green, filled=true
        radius = 1.0;
    }

    // Constructor 2: hanya radius
    public Circle(double radius) {
        super();
        this.radius = radius;
    }

    // Constructor 3: radius + color + filled
    public Circle(double radius, String color, boolean filled) {
        super(color, filled);  // panggil Shape(color, filled)
        this.radius = radius;
    }

    public double getRadius() { return radius; }
    public void setRadius(double radius) { this.radius = radius; }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        // Format: "A Circle with radius=xxx, which is a subclass of [Shape.toString()]"
        return "A Circle with radius=" + radius + ", which is a subclass of " + super.toString();
    }
}
