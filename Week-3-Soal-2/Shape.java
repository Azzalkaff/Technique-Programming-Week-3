public class Shape {
    private String color;
    private boolean filled;

    // No-arg constructor: default green + true
    public Shape() {
        color = "green";
        filled = true;
    }

    // Constructor dengan parameter
    public Shape(String color, boolean filled) {
        this.color = color;
        this.filled = filled;
    }

    // Getter & Setter
    public String getColor() { 
        return color; }
        
    public void setColor(String color) { 
        this.color = color; }

    public boolean isFilled() { 
        return filled; }   // boolean pakai "is", bukan "get"

    public void setFilled(boolean filled) { 
        this.filled = filled; }

    @Override
    public String toString() {
        // Format persis seperti instruksi modul
        String fillStatus = filled ? "filled" : "Not filled";
        return "A Shape with color of " + color + " and " + fillStatus;
    }
}