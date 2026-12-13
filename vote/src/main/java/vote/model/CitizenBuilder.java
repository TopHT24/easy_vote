package vote.model;

import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Map;

/**
 * Builder reading a Yaml file to build a Citizen object.
 */
public class CitizenBuilder {
    
    private File file;

    /**
     * @param f Yaml file describing the Citizen.
     */
    public CitizenBuilder(final File f) {
        this.file = f;
    }
    
    /**
     * @param filename Name of the Yaml file describing the Citizen.
     */
    public CitizenBuilder(final String filename) {
        this.file = new File(filename);
    }
    
    /**
     * Build the Citizen from the Yaml file provided to the constructor.
     */
    public Citizen build() {
        Yaml yaml = new Yaml();
        Map<String, Object> map;
        try {
            map = yaml.load(new FileInputStream(file));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            throw new Error(e);
        }
    
        Citizen a = new Citizen((String) map.get("name"),
                (String) map.get("sex"), (int) map.get("age"),
                (String) map.get("code"));

        return a;
    }
}


