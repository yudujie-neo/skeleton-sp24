package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

/**
 * A library of simple file operations. Feel free to modify this file.
 * 中文：提供简单文件操作的工具库，你可以修改此文件。
 */
public class FileUtils {
    /**
     * Writes the specified contents to a file with the given filename.
     * 中文：将指定内容写入给定文件名的文件。
     *
     * @param filename The name of the file to write to.
     * 中文：要写入的文件名。
     * @param contents The contents to write to the file.
     * 中文：要写入文件的内容。
     * @throws RuntimeException if an IOException occurs during the write operation.
     * 中文：写入时发生 IOException 则抛出 RuntimeException。
     */
    public static void writeFile(String filename, String contents) {
        try {
            Files.writeString(new File(filename).toPath(), newlineReplacer(contents));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * Reads the contents of a file with the given filename.
     * 中文：读取给定文件名的文件内容。
     *
     * @param filename The name of the file to read from.
     * 中文：要读取的文件名。
     * @return The contents of the file as a String.
     * 中文：以字符串形式返回文件内容。
     * @throws RuntimeException if an IOException occurs during the read operation.
     * 中文：读取时发生 IOException 则抛出 RuntimeException。
     */
    public static String readFile(String filename) {
        try {
            return newlineReplacer(Files.readString(new File(filename).toPath()));
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * Checks if a file with the given filename exists.
     * 中文：检查给定文件名的文件是否存在。
     *
     * @param filename The name of the file to check for existence.
     * 中文：要检查是否存在的文件名。
     * @return true if the file exists, false otherwise.
     * 中文：文件存在时返回 true，否则返回 false。
     */
    public static boolean fileExists(String filename) {
        return new File(filename).exists();
    }

    /**
     * Removes '\r' character from strings for improved compatability for this lab between Windows and other systems
     * 中文：从字符串中删除回车符，以改善本实验在 Windows 与其他系统间的兼容性。
     * @param contents
     * @return contents minus the '\r' char
     * 中文：返回删除回车符后的内容。
     */
    private static String newlineReplacer(String contents) {
        return contents.replace("\r", "");
    }
}
