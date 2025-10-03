package EX1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class FileUtils {

    public static boolean exists(String path) {
        return Files.exists(Path.of(path));
    }

    public static boolean delete(String path) throws IOException {
        return Files.deleteIfExists(Path.of(path));
    }

    public static void copy(String src, String dest) throws IOException {
        Files.copy(Path.of(src), Path.of(dest), StandardCopyOption.REPLACE_EXISTING);
    }

    public static void rename(String src, String dest) throws IOException {
        Files.move(Path.of(src), Path.of(dest), StandardCopyOption.REPLACE_EXISTING);
    }

    public static String readAll(String path) throws IOException {
        return Files.readString(Path.of(path));
    }

    public static void writeAll(String path, String content) throws IOException {
        Files.writeString(Path.of(path), content);
    }
}
