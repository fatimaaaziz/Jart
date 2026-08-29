package geometrical_shapes;

import java.awt.Color;
import java.util.Random;


public class Point implements Drawable {

    public int x;
    public int y;
    private Color color;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public static   Point random(int width, int height) {
        Random random = new Random();
        int x1 = random.nextInt(width + 1);
        int y1 = random.nextInt(height + 1);
        return new Point(x1, y1);
    }
@Override 
    public void draw(Displayable displayable) {
        displayable.display(this.x, this.y, randomColor());

    }

    ;

    public void draw(Displayable displayable, Color C) {
        displayable.display(this.x, this.y, C);

    }

    ;
@Override 
     public Color getColor() {

        return this.color;

    }

    private Color randomColor() {
        Random random = new Random();
        return new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
    }
;
}
