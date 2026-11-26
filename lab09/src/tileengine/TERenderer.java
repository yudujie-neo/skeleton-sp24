package tileengine;

import edu.princeton.cs.algs4.StdDraw;

import java.awt.Color;
import java.awt.Font;

/**
 * Utility class for rendering tiles. You do not need to modify this file. You're welcome
 * to, but be careful. We strongly recommend getting everything else working before
 * messing with this renderer, unless you're trying to do something fancy like
 * allowing scrolling of the screen or tracking the avatar or something similar.
 * 中文：这是渲染图块的工具类，无需修改；如果修改，请小心。强烈建议先让其他部分运行正常，除非你要实现屏幕滚动、跟踪角色等功能。
 */
public class TERenderer {
    private static final int TILE_SIZE = 16;
    private int width;
    private int height;
    private int xOffset;
    private int yOffset;

    /**
     * Same functionality as the other initialization method. The only difference is that the xOff
     * and yOff parameters will change where the renderFrame method starts drawing. For example,
     * if you select w = 60, h = 30, xOff = 3, yOff = 4 and then call renderFrame with a
     * TETile[50][25] array, the renderer will leave 3 tiles blank on the left, 7 tiles blank
     * on the right, 4 tiles blank on the bottom, and 1 tile blank on the top.
     * 中文：功能与另一个初始化方法相同，但 xOff、yOff 会改变 renderFrame 的起始绘制位置。
     * 例如 w=60、h=30、xOff=3、yOff=4，绘制 TETile[50][25] 时，
     * 左、右、下、上分别留空 3、7、4、1 格。
     * @param w width of the window in tiles
     * 中文：窗口宽度，以图块数计。
     * @param h height of the window in tiles.
     * 中文：窗口高度，以图块数计。
     */
    public void initialize(int w, int h, int xOff, int yOff) {
        this.width = w;
        this.height = h;
        this.xOffset = xOff;
        this.yOffset = yOff;
        StdDraw.setCanvasSize(width * TILE_SIZE, height * TILE_SIZE);
        Font font = new Font("Monaco", Font.BOLD, TILE_SIZE - 2);
        StdDraw.setFont(font);      
        StdDraw.setXscale(0, width);
        StdDraw.setYscale(0, height);

        StdDraw.clear(new Color(0, 0, 0));

        StdDraw.enableDoubleBuffering();
        StdDraw.show();
    }

    /**
     * Initializes StdDraw parameters and launches the StdDraw window. w and h are the
     * width and height of the world in number of tiles. If the TETile[][] array that you
     * pass to renderFrame is smaller than this, then extra blank space will be left
     * on the right and top edges of the frame. For example, if you select w = 60 and
     * h = 30, this method will create a 60 tile wide by 30 tile tall window. If
     * you then subsequently call renderFrame with a TETile[50][25] array, it will
     * leave 10 tiles blank on the right side and 5 tiles blank on the top side. If
     * you want to leave extra space on the left or bottom instead, use the other
     * initializatiom method.
     * 中文：初始化 StdDraw 参数并打开窗口，w、h 是世界宽高（以图块数计）。
     * 若传给 renderFrame 的数组较小，右侧和顶部会留空。例如 w=60、h=30，
     * 绘制 TETile[50][25] 时右侧空 10 格、顶部空 5 格。
     * 若要在左侧或底部留空，请使用另一个初始化方法。
     * @param w width of the window in tiles
     * 中文：窗口宽度，以图块数计。
     * @param h height of the window in tiles.
     * 中文：窗口高度，以图块数计。
     */
    public void initialize(int w, int h) {
        initialize(w, h, 0, 0);
    }

    /**
     * Takes in a 2d array of TETile objects and renders the 2d array to the screen, starting from
     * xOffset and yOffset.
     * 中文：接收二维 TETile 数组，从 xOffset 和 yOffset 指定的位置开始绘制到屏幕。
     *
     * If the array is an NxM array, then the element displayed at positions would be as follows,
     * given in units of tiles.
     * 中文：对于 N×M 数组，各元素的显示位置如下（单位为图块）：
     *
     *              positions   xOffset |xOffset+1|xOffset+2| .... |xOffset+world.length
     *                     
     * startY+world[0].length   [0][M-1] | [1][M-1] | [2][M-1] | .... | [N-1][M-1]
     *                    ...    ......  |  ......  |  ......  | .... | ......
     *               startY+2    [0][2]  |  [1][2]  |  [2][2]  | .... | [N-1][2]
     *               startY+1    [0][1]  |  [1][1]  |  [2][1]  | .... | [N-1][1]
     *                 startY    [0][0]  |  [1][0]  |  [2][0]  | .... | [N-1][0]
     *
     * By varying xOffset, yOffset, and the size of the screen when initialized, you can leave
     * empty space in different places to leave room for other information, such as a GUI.
     * This method assumes that the xScale and yScale have been set such that the max x
     * value is the width of the screen in tiles, and the max y value is the height of
     * the screen in tiles.
     * 中文：调整偏移量和初始化时的屏幕尺寸，可在不同位置留空以放置 GUI 等信息。本方法假定 xScale、yScale 的最大值分别为屏幕宽度和高度（以图块数计）。
     * @param world the 2D TETile[][] array to render
     * 中文：要渲染的二维 TETile[][] 数组。
     */
    public void renderFrame(TETile[][] world) {
        int numXTiles = world.length;
        int numYTiles = world[0].length;
        StdDraw.clear(new Color(0, 0, 0));
        for (int x = 0; x < numXTiles; x += 1) {
            for (int y = 0; y < numYTiles; y += 1) {
                if (world[x][y] == null) {
                    throw new IllegalArgumentException("Tile at position x=" + x + ", y=" + y
                            + " is null.");
                }
                world[x][y].draw(x + xOffset, y + yOffset);
            }
        }
        StdDraw.show();
    }
}
