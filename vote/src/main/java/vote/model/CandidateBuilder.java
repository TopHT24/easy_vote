package vote.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;

import org.yaml.snakeyaml.Yaml;

/**
 * Builder reading a Yaml file to build an Candidate object.
 */
public class CandidateBuilder {

    private File file;

    /**
     * @param f Yaml file describing the Candidate.
     */
    public CandidateBuilder(final File f) {
        this.file = f;
    }

    /**
     * @param filename Name of the Yaml file describing the Candidate.
     */
    public CandidateBuilder(final String filename) {
        this.file = new File(filename);
    }

    /**
     * Build the Candidate from the Yaml file provided to the constructor.
     */
    public Candidate build() {
        Yaml yaml = new Yaml();
        Map<String, Object> map;
        try {
            map = yaml.load(new FileInputStream(file));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            throw new Error(e);
        }

        Candidate a = new Candidate((String) map.get("name"));

        // Cast may fail if the Yaml is incorrect. Ideally we should provide
        // clean error messages.
        @SuppressWarnings("unchecked")
        List<String> proposals = (List<String>) map.get("proposals");
        a.setProposals(proposals);
        return a;
    }
}
