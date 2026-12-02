package org.example.Utils;

import org.example.App;

import java.net.URISyntaxException;
import java.nio.file.Path;

public class AppPaths {
    public final Path appFile;
    public final Path mainFolder;
    public final Path jsonFile;

    public AppPaths() {
        try {

            appFile = Path.of(App.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            mainFolder = appFile.getParent();
            jsonFile = mainFolder.resolve(App.CONFIG_FILE_NAME);

        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }
}
