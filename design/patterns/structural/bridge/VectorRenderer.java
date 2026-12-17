package design.patterns.structural.bridge;

public class VectorRenderer implements Renderer {
    @Override
    public void render(String shape) {
        System.out.println("Rendering " + shape + " using lines (vectors)");
    }
}
