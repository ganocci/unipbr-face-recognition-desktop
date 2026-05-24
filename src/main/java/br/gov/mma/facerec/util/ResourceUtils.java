package br.gov.mma.facerec.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;

public final class ResourceUtils {
    private ResourceUtils() {}

    public static String extractResourceToTempFile(String resourcePath, String suffix) {
        try (InputStream input = ResourceUtils.class.getResourceAsStream(resourcePath)) {
            if (input == null) {
                throw new IllegalStateException("Recurso não encontrado: " + resourcePath);
            }
            File temp = Files.createTempFile("cascade-", suffix).toFile();
            temp.deleteOnExit();
            try (FileOutputStream output = new FileOutputStream(temp)) {
                input.transferTo(output);
            }
            return temp.getAbsolutePath();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao extrair recurso: " + resourcePath, e);
        }
    }
}
