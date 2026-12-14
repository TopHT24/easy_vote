package vote.model;

import org.yaml.snakeyaml.Yaml;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Map;

/**
 * Lit un fichier Yaml pour creer l'administrateur.
 */
public class AdminBuilder {
    private final File file;

    /**
     * @param file le fichier Yaml de l'administrateur.
     */
    public AdminBuilder(final File file) {
        this.file = file;
    }

    /**
     * @return l'administrateur decrit dans le fichier.
     */
    public Admin build() {
        try (FileInputStream input = new FileInputStream(file)) {
            Map<String, Object> map = new Yaml().load(input);
            return new Admin((String) map.get("name"), (String) map.get("code"));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
