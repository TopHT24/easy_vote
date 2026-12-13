package vote.model;

import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Builder reading Yaml files in a directory to build candidates.
 */
public class CandidateListBuilder {

    private File directory;

    /**
     * @param directory Directory from which Yaml files for candidates should be loaded.
     */
    public CandidateListBuilder(final File directory) {
        this.directory = directory;
    }

    /**
     * Build the list of candidates.
     */
    public Set<Candidate> build() {
        Set<Candidate> candidates = new LinkedHashSet<>();
        for (File f : directory.listFiles()) {
            if (f.isFile() && f.getName().endsWith(".yaml")) {
                Candidate a = new CandidateBuilder(f).build();
                candidates.add(a);
            }
        }
        return candidates;
    }
}
