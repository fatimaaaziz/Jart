package geometrical_shapes;

public class Main {
    public static void main(String[] args) {
       try {
             Image image = new Image(-100, 0);
        Rectangle rectangle = new Rectangle(new Point(100, 100), new Point(700, 800));
        rectangle.draw(image);
        Triangle triangle = new Triangle(new Point(500, 500), new Point(300, 700), new Point(600, 900));
        triangle.draw(image);
        Line line = new Line(new Point(0, 0), new Point(300, 395));
        line.draw(image);
        Point point = new Point(11,11);
        point.draw(image);
        image.save("image.png");

           
       } catch (Exception e) {
        System.err.println("Errore: "+e);
       }
   
        // for (int i = 0; i < 50; i++) {
        //     Line lines = Line.random(1000, 1000);
        //     lines.draw(image);
        // }
     
    }
}
