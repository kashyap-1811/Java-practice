package design.patterns.structural.bridge;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(new VectorRenderer());
        circle.draw();

        Rectangle rectangle = new Rectangle(new PixelRenderer());
        rectangle.draw();
    }
}
