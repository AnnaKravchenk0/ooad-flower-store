package ua.edu.ucu.apps.flowerstore.image;

import java.nio.file.Path;

/** Virtual proxy for {@link RealImage}: lazily loads the image on the first {@link #display()} call. */
public class ProxyImage implements MyImage {
    private final Path path;
    private RealImage realImage;

    public ProxyImage(Path path) {
        if (path == null) {
            throw new IllegalArgumentException("Path must not be null");
        }
        this.path = path;
    }

    @Override
    public String display() {
        if (realImage == null) {
            realImage = new RealImage(path);
        }
        return realImage.display();
    }
}
