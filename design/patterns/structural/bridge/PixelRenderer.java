package design.patterns.structural.bridge;

public class PixelRenderer implements Renderer {
    @Override
    public void render(String shape) {
        System.out.println("Rendering " + shape + " pixel by pixel");
    }
}
