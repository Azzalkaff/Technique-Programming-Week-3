public class Circle {
    private double radius;
    private String color;

    // Constructor 1: default
    public Circle() {
        radius = 1.0;
        color = "red";
    }

    // Constructor 2: hanya radius
    public Circle(double r) {
        radius = r;
        color = "red";
    }

    // Constructor 3: radius + color  ← INI YANG DITAMBAH
    public Circle(double r, String color) {
        radius = r;
        this.color = color;
    }

    public double getRadius() { return radius; }
    public String getColor()  { return color; }         // getter color
    public void setColor(String color) { this.color = color; } // setter color

    public double getArea() {
        return radius * radius * Math.PI;
    }

    public String toString() {
        return "Circle[radius=" + radius + ", color=" + color + "]";
    }
}