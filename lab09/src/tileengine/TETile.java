package tileengine;

import java.awt.Color;
import java.util.Arrays;
import java.util.Random;

import edu.princeton.cs.algs4.StdDraw;

/**
 * The TETile object is used to represent a single tile in your world. A 2D array of tiles make up a
 * board, and can be drawn to the screen using the TERenderer class.
 * 中文：TETile 对象表示世界中的一个图块；二维图块数组构成棋盘，可用 TERenderer 绘制到屏幕。
 *
 * All TETile objects must have a character, textcolor, and background color to be used to represent
 * the tile when drawn to the screen. You can also optionally provide a path to an image file of an
 * appropriate size (16x16) to be drawn in place of the unicode representation. If the image path
 * provided cannot be found, draw will fallback to using the provided character and color
 * representation, so you are free to use image tiles on your own computer.
 * 中文：每个图块都需要字符、文字颜色和背景色。也可提供尺寸合适（16×16）的图片路径，
 * 以图片代替 Unicode 字符；找不到图片时会退回到给定的字符和颜色，因此可以在自己的电脑上使用图片图块。
 *
 * The provided TETile is immutable, i.e. none of its instance variables can change. You are welcome
 * to make your TETile class mutable, if you prefer.
 * 中文：提供的 TETile 不可变，即实例变量不能更改；如果愿意，也可以把它改为可变类。
 */

public class TETile {
    private final char character; // Do not rename character or the autograder will break.
    // 中文：不要重命名 character，否则自动评分程序会出错。
    private final Color textColor;
    private final Color backgroundColor;
    private final String description;
    private final String filepath;

    /**
     * Full constructor for TETile objects.
     * 中文：TETile 对象的完整构造方法。
     * @param character The character displayed on the screen.
     * 中文：在屏幕上显示的字符。
     * @param textColor The color of the character itself.
     * 中文：字符本身的颜色。
     * @param backgroundColor The color drawn behind the character.
     * 中文：字符背后的背景色。
     * @param description The description of the tile, shown in the GUI on hovering over the tile.
     * 中文：图块描述，鼠标悬停在图块上时显示在 GUI 中。
     * @param filepath Full path to image to be used for this tile. Must be correct size (16x16)
     * 中文：图块所用图片的完整路径，图片尺寸必须为 16×16。
     */
    public TETile(char character, Color textColor, Color backgroundColor, String description,
                  String filepath) {
        this.character = character;
        this.textColor = textColor;
        this.backgroundColor = backgroundColor;
        this.description = description;
        this.filepath = filepath;
    }

    /**
     * Constructor without filepath. In this case, filepath will be null, so when drawing, we
     * will not even try to draw an image, and will instead use the provided character and colors.
     * 中文：不带 filepath 的构造方法；此时 filepath 为 null，绘制时不尝试使用图片，而直接使用给定字符和颜色。
     * @param character The character displayed on the screen.
     * 中文：在屏幕上显示的字符。
     * @param textColor The color of the character itself.
     * 中文：字符本身的颜色。
     * @param backgroundColor The color drawn behind the character.
     * 中文：字符背后的背景色。
     * @param description The description of the tile, shown in the GUI on hovering over the tile.
     * 中文：图块描述，鼠标悬停在图块上时显示在 GUI 中。
     */
    public TETile(char character, Color textColor, Color backgroundColor, String description) {
        this.character = character;
        this.textColor = textColor;
        this.backgroundColor = backgroundColor;
        this.description = description;
        this.filepath = null;
    }

    /**
     * Creates a copy of TETile t, except with given textColor.
     * 中文：复制 TETile t，但使用给定的 textColor。
     * @param t tile to copy
     * 中文：要复制的图块。
     * @param textColor foreground color for tile copy
     * 中文：图块副本的前景色。
     */
    public TETile(TETile t, Color textColor) {
        this(t.character, textColor, t.backgroundColor, t.description, t.filepath);
    }


    /**
     * Draws the tile to the screen at location x, y. If a valid filepath is provided,
     * we draw the image located at that filepath to the screen. Otherwise, we fall
     * back to the character and color representation for the tile.
     * 中文：在屏幕坐标 x、y 处绘制图块；若路径有效则绘制图片，否则使用图块的字符和颜色。
     *
     * Note that the image provided must be of the right size (16x16). It will not be
     * automatically resized or truncated.
     * 中文：图片必须为 16×16，不会自动缩放或裁剪。
     * @param x x coordinate
     * 中文：x 坐标。
     * @param y y coordinate
     * 中文：y 坐标。
     */
    public void draw(double x, double y) {
        if (filepath != null) {
            try {
                StdDraw.picture(x + 0.5, y + 0.5, filepath);
                return;
            } catch (IllegalArgumentException e) {
                // Exception happens because the file can't be found. In this case, fail silently
                // and just use the character and background color for the tile.
                // 中文：找不到文件时会发生异常；此处静默处理，改用图块的字符和背景色。
            }
        }

        StdDraw.setPenColor(backgroundColor);
        StdDraw.filledSquare(x + 0.5, y + 0.5, 0.5);
        StdDraw.setPenColor(textColor);
        StdDraw.text(x + 0.5, y + 0.5, Character.toString(character()));
    }

    /** Character representation of the tile. Used for drawing in text mode.
     * 中文：图块的字符表示，用于文本模式绘制。
     * @return character representation
     * 中文：返回字符表示。
     */
    public char character() {
        return character;
    }

    /**
     * Description of the tile. Useful for displaying mouseover text or
     * testing that two tiles represent the same type of thing.
     * 中文：图块描述，可用于显示鼠标悬停文本或检查两个图块是否表示同一类型。
     * @return description of the tile
     * 中文：返回图块描述。
     */
    public String description() {
        return description;
    }

    /**
     * Creates a copy of the given tile with a slightly different text color. The new
     * color will have a red value that is within dr of the current red value,
     * and likewise with dg and db.
     * 中文：复制给定图块并略微改变文字颜色；新颜色的红色值与原值之差不超过 dr，绿色和蓝色分别同理受 dg、db 限制。
     * @param t the tile to copy
     * 中文：要复制的图块。
     * @param dr the maximum difference in red value
     * 中文：红色值的最大差值。
     * @param dg the maximum difference in green value
     * 中文：绿色值的最大差值。
     * @param db the maximum difference in blue value
     * 中文：蓝色值的最大差值。
     * @param r the random number generator to use
     * 中文：要使用的随机数生成器。
     */
    public static TETile colorVariant(TETile t, int dr, int dg, int db, Random r) {
        Color oldColor = t.textColor;
        int newRed = newColorValue(oldColor.getRed(), dr, r);
        int newGreen = newColorValue(oldColor.getGreen(), dg, r);
        int newBlue = newColorValue(oldColor.getBlue(), db, r);

        Color c = new Color(newRed, newGreen, newBlue);

        return new TETile(t, c);
    }

    private static int newColorValue(int v, int dv, Random r) {
        int rawNewValue = r.nextInt(v - dv, v + dv + 1);

        // make sure value doesn't fall outside of the range 0 to 255.
        // 中文：确保数值不超出 0 到 255 的范围。
        return Math.min(255, Math.max(0, rawNewValue));
    }

    /**
     * Converts the given 2D array to a String. Handy for debugging.
     * Note that since y = 0 is actually the bottom of your world when
     * drawn using the tile rendering engine, this print method has to
     * print in what might seem like backwards order (so that the 0th
     * row gets printed last).
     * 中文：将给定二维数组转为字符串，便于调试。图块引擎绘制时 y=0 位于世界底部，因此打印顺序看起来是反向的（第 0 行最后打印）。
     * @param world the 2D world to print
     * 中文：要打印的二维世界。
     * @return string representation of the world
     * 中文：返回世界的字符串表示。
     */
    public static String toString(TETile[][] world) {
        int width = world.length;
        int height = world[0].length;
        StringBuilder sb = new StringBuilder();

        for (int y = height - 1; y >= 0; y -= 1) {
            for (int x = 0; x < width; x += 1) {
                if (world[x][y] == null) {
                    throw new IllegalArgumentException("Tile at position x=" + x + ", y=" + y
                            + " is null.");
                }
                sb.append(world[x][y].character());
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    /**
     * Makes a copy of the given 2D tile array.
     * 中文：复制给定的二维图块数组。
     * @param tiles the 2D array to copy
     * 中文：要复制的二维数组。
     **/
    public static TETile[][] copyOf(TETile[][] tiles) {
        if (tiles == null) {
            return null;
        }

        TETile[][] copy = new TETile[tiles.length][];

        int i = 0;
        for (TETile[] column : tiles) {
            copy[i] = Arrays.copyOf(column, column.length);
            i += 1;
        }

        return copy;
    }
}
