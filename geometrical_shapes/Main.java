package geometrical_shapes;

public class Main {
    public static void main(String[] args) {
        Image image = new Image(1000, 1000);
        Rectangle rectangle = new Rectangle(new Point(100, 100), new Point(700, 800));
        rectangle.draw(image);
        Triangle triangle = new Triangle(new Point(500, 500), new Point(300, 700), new Point(300, 900));
        triangle.draw(image);
        Line line = new Line(new Point(100, 170), new Point(300, 395));
        line.draw(image);
        Point point = new Point(500,500);
        point.draw(image);

        // for (int i = 0; i < 50; i++) {
        //     Circle circle = Circle.random(image.getWidth(), image.getHeight());
        //     circle.draw(image);
        // }
     
        image.save("image.png");
    }
}
