package geometrical_shapes;
import java.awt.Color;

/**
 * Interface for objects that can be drawn onto a Displayable surface.
 */
public interface Drawable {
    void draw(Displayable displayable);
    Color getColor();
}
