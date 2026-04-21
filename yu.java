import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

public class yu {
S
    public static void main(String[] args) {
        try {
            // 輸入圖片路徑
            String inputPath = "C:\\images\\0001.jpg";
            String outputPath = "C:\\images\\edge_output.jpg";

            BufferedImage img = ImageIO.read(new File(inputPath));
            int width = img.getWidth();
            int height = img.getHeight();

            // 灰階陣列
            int[][] gray = new int[width][height];

            // 1. 先轉灰階
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    Color c = new Color(img.getRGB(x, y));
                    int r = c.getRed();
                    int g = c.getGreen();
                    int b = c.getBlue();

                    int grayValue = (int)(0.299 * r + 0.587 * g + 0.114 * b);
                    gray[x][y] = grayValue;
                }
            }

            // 建立輸出圖片
            BufferedImage edgeImg = new BufferedImage(width, height, BufferedImage.TYPE_BYTE_GRAY);

            int threshold = 30; // 門檻值，可自己調整

            // 2. 計算邊緣
            for (int y = 1; y < height - 1; y++) {
                for (int x = 1; x < width - 1; x++) {
                    int ix = (gray[x + 1][y] - gray[x - 1][y]) / 2;
                    int iy = (gray[x][y + 1] - gray[x][y - 1]) / 2;

                    int g = (int)Math.sqrt(ix * ix + iy * iy);

                    if (g > threshold) {
                        edgeImg.setRGB(x, y, Color.WHITE.getRGB());
                    } else {
                        edgeImg.setRGB(x, y, Color.BLACK.getRGB());
                    }
                }
            }

            // 3. 儲存結果
            ImageIO.write(edgeImg, "jpg", new File(outputPath));

            System.out.println("邊緣偵測完成！");
            System.out.println("輸出檔案位置: " + outputPath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}