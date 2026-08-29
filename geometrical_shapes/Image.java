package geometrical_shapes;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

/**
 * Represents a drawable image surface that implements Displayable. Pixels can
 * be drawn onto it, and the result can be saved to a PNG file.
 */
public class Image implements Displayable {

    private int width;
    private int height;
    private BufferedImage bufferedImage;

    public Image(int width, int height) {
        if (width <= 0 || height <= 0) {
            this.width = 1;
            this.height = 1;
        } else {
            this.width = width;
            this.height = height;
        }

        this.bufferedImage = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);

        // Fill with white background
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                bufferedImage.setRGB(x, y, Color.BLACK.getRGB());
            }
        }
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public void display(int x, int y, Color color) {
        if (x >= 0 && x < width && y >= 0 && y < height) {
            bufferedImage.setRGB(x, y, color.getRGB());
        }
    }

    @Override
    public void save(String filename) {
        try {
            File outputFile = new File(filename);
            ImageIO.write(bufferedImage, "png", outputFile);
            System.out.println("Image saved to " + outputFile.getAbsolutePath());
        } catch (IOException e) {
            System.err.println("Error saving image: " + e.getMessage());
        }
    }
}
