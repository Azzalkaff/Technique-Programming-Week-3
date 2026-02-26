public class Cylinder extends Circle {
    private double height;

    public Cylinder() {
        super();
        this.height = 1.0;
    }

    public Cylinder(double height) {
        super();
        this.height = height;
    }

    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }

    public double getHeight() { return height; }

    // SOAL 1B: override getArea() → luas permukaan tabung
    @Override
    public double getArea() {
        double baseArea = super.getArea(); // pakai getArea() milik Circle
        return 2 * Math.PI * getRadius() * height + 2 * baseArea;
    }

    // SOAL 1B: fix getVolume() pakai super.getArea()
    public double getVolume() {
        return super.getArea() * height; // super. agar pakai luas lingkaran, bukan luas permukaan
    }

    // SOAL 1C: toString()
    @Override
    public String toString() {
        return "Cylinder: subclass of " + super.toString() + " height=" + height;
    }
}