package org;


import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Application {
    public static void main(String[] args) throws InterruptedException, IOException {

        String dir = ConfigLoader.getProperty("user.contentdir");
        Path path = Paths.get(System.getProperty("user.home"), dir);
        List<File> images = getImages(path);
        for (File image : images) {
            System.out.println(image.getName());
        }

    }

    public static List<File> getImages(Path dir) throws IOException {
        try (Stream<Path> files = Files.list(dir)) {
            return files.filter(Files::isRegularFile).filter(Files::isReadable).map(Path::toFile).filter(file -> {
                try {
                    return ImageIO.read(file) != null;
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }).collect(Collectors.toList());
        }
    }
}
