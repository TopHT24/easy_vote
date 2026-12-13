package vote.model;

import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Builder reading Yaml files in a directory to build Citizens.
 */
public class CitizenListBuilder {
    
    private File directory;

    /**
     * @param directory Directory from which Yaml files for Citizens should be loaded.
     */
    public CitizenListBuilder(final File directory) {
        this.directory = directory;
    }

    /**
     * Build the list of Citizens.
     */
    public Set<Citizen> build() {
        Set<Citizen> citizens = new LinkedHashSet<>();
        for (File f : directory.listFiles()) {
            if (f.isFile() && f.getName().endsWith(".yaml")) {
                Citizen a = new CitizenBuilder(f).build();
                citizens.add(a);
            }
        }
        return citizens;
    }
}


