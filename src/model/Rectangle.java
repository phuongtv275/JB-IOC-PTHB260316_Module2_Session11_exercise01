package model;

public class Rectangle extends Shape implements Drawable {
    private float width;
    private float height;

    public Rectangle(String name, float width, float height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.printf("Width: %.2f, Height: %.2f\n", width, height);
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}
