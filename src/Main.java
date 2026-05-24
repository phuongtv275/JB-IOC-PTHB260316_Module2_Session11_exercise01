import model.*;

public class Main {
    static void main(String[] args) {
        Shape[] shapes = new Shape[2];
        shapes[0] = new Rectangle("Hình Chữ Nhật A", 5.0f, 4.0f);
        shapes[1] = new Circle("Hình Tròn B", 3.0f);

        for (Shape s : shapes) {
            s.displayInfo();
            System.out.printf("Diện tích: %.2f\n", s.getArea());
            System.out.printf("Chu vi: %.2f\n", s.getPerimeter());
            if (s instanceof Drawable d) {
                d.draw();
            }
            System.out.println("---------------------------------");
        }

    }
}
