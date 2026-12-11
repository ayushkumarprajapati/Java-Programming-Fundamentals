// Demonstrate an interface and two implementations.
public class AbstractionDemo {
    interface Shape { int area(); }
    static class Square implements Shape {
        private final int side;
        Square(int side) { this.side = side; }
        public int area() { return side * side; }
    }
    static class Rectangle implements Shape {
        private final int width, height;
        Rectangle(int width, int height) { this.width = width; this.height = height; }
        public int area() { return width * height; }
    }
    public static void main(String[] args) {
        Shape[] shapes = {new Square(4), new Rectangle(5, 3)};
        for (Shape shape : shapes) System.out.println(shape.area());
    }
}
