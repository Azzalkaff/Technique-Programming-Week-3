public class Square extends Rectangular {

    // Constructor 1: default (side = 1.0)
    public Square() {
        super(1.0, 1.0);
    }

    // Constructor 2: dengan side
    public Square(double side) {
        super(side, side);   // paksa width dan length sama
    }

    // Constructor 3: side + color + filled
    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    public double getSide() {
        return getWidth();   // width == length, ambil salah satu
    }

    public void setSide(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    // Override setWidth → paksa length ikut berubah
    @Override
    public void setWidth(double side) {
        super.setWidth(side);
        super.setLength(side);  // jaga geometri persegi
    }

    // Override setLength → paksa width ikut berubah
    @Override
    public void setLength(double side) {
        super.setWidth(side);   // jaga geometri persegi
        super.setLength(side);
    }

    @Override
    public String toString() {
        return "A Square with side=" + getWidth()
               + ", which is a subclass of " + super.toString();
    }
}