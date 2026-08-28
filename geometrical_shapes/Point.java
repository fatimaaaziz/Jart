package geometrical_shapes;

public class Point {

    private double x;
    private double y;

    public Point() {
        this.x = Math.random();
        this.y = Math.random();
    }

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return this.x;
    }

    public double getY() {
        return this.y;
    }

    public void setX(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public Point random(int width, int hieght) {
        double x1 = (double) (Math.random() * (width + 1));
        double y1 = (double) (Math.random() * (hieght + 1));
        return new Point(x1, y1);
    }

}
