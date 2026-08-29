package geometrical_shapes;
import java.awt.Color;

/**
 * Interface for objects that can display and save graphical content.
 */
public interface Displayable {
    void display(int x, int y, Color color);
    void save(String string);
}
