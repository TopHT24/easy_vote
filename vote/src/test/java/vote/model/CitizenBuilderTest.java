package vote.model;

import org.junit.jupiter.api.Test;

import java.io.File;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

/**
 * Tests pour la classe CitizenBuilder.
 */
public class CitizenBuilderTest {

    /**
     * Teste la création d'un citoyen à partir du nom d'un fichier.
     */
    @Test
    public void creerCitoyenAvecNomDuFichier() {
        CitizenBuilder builder = new CitizenBuilder("src/test/resources/citoyens/citoyen1.yaml");

        Citizen citoyen = builder.build();

        assertThat(citoyen.getName(), is("Alice"));
        assertThat(citoyen.getSex(), is("F"));
        assertThat(citoyen.getAge(), is(22));
        assertThat(citoyen.getCode(), is("TEST-ALICE"));
    }

    /**
     * Teste la création d'un citoyen à partir d'un objet File.
     */
    @Test
    public void creerCitoyenAvecFichier() {
        File fichier = new File("src/test/resources/citoyens/citoyen2.yaml");
        CitizenBuilder builder = new CitizenBuilder(fichier);

        Citizen citoyen = builder.build();

        assertThat(citoyen.getName(), is("Bob"));
        assertThat(citoyen.getSex(), is("M"));
        assertThat(citoyen.getAge(), is(27));
        assertThat(citoyen.getCode(), is("TEST-BOB"));
    }

}
