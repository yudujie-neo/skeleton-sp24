package gameoflife;

import tileengine.TERenderer;
import tileengine.TETile;
import tileengine.Tileset;

/**
 *  Draws a world that is mostly empty except for a small region.
 * 中文：绘制一个除小块区域外大部分为空的世界。
 */
public class BoringWorldDemo {

    private static final int WIDTH = 60;
    private static final int HEIGHT = 30;

    public static void main(String[] args) {
        // initialize the tile rendering engine with a window of size WIDTH x HEIGHT
        // 中文：初始化图块渲染引擎，窗口大小为 WIDTH × HEIGHT。
        TERenderer ter = new TERenderer();
        ter.initialize(WIDTH, HEIGHT);

        // initialize tiles
        // 中文：初始化图块。
        TETile[][] world = new TETile[WIDTH][HEIGHT];
        for (int x = 0; x < WIDTH; x++) {
            for (int y = 0; y < HEIGHT; y++) {
                world[x][y] = Tileset.NOTHING;
            }
        }

        // fills in a block 15 tiles wide by 5 tiles tall
        // 中文：填充一个宽 15 格、高 5 格的区域。
        for (int x = 20; x < 35; x++) {
            for (int y = 5; y < 10; y++) {
                world[x][y] = Tileset.WALL;
            }
        }

        // draws the world to the screen
        // 中文：将世界绘制到屏幕上。
        ter.renderFrame(world);
    }


}
