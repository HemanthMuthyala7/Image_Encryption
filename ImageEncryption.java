import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class ImageEncryption {

    // XOR each pixel with key (0–255). Same method used for encrypt & decrypt.
    public static BufferedImage processImage(BufferedImage original, int key) {
        int width = original.getWidth();
        int height = original.getHeight();
        BufferedImage result = new BufferedImage(width, height, original.getType());

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int rgba = original.getRGB(x, y);

                int alpha = (rgba >> 24) & 0xff;
                int red   = (rgba >> 16) & 0xff;
                int green = (rgba >> 8)  & 0xff;
                int blue  = rgba & 0xff;

                // XOR with key
                red   = red ^ key;
                green = green ^ key;
                blue  = blue ^ key;

                int newRGBA = (alpha << 24) | (red << 16) | (green << 8) | blue;
                result.setRGB(x, y, newRGBA);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Simple Image Encryption Tool ===");
        System.out.print("Enter input image path (e.g., input.png): ");
        String inputPath = sc.nextLine();

        System.out.print("Enter output image path (e.g., output.png): ");
        String outputPath = sc.nextLine();

        System.out.print("Enter key (0–255): ");
        int key = sc.nextInt();
        sc.close();

        try {
            BufferedImage original = ImageIO.read(new File(inputPath));
            BufferedImage processed = processImage(original, key);
            ImageIO.write(processed, "png", new File(outputPath));
            System.out.println("Done! Saved to " + outputPath);
            System.out.println("Tip: Run again on the encrypted image with same key to decrypt.");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
