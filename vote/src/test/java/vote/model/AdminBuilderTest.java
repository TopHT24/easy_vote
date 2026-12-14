package vote.model;

import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.UncheckedIOException;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests pour la classe AdminBuilder.
 */
public class AdminBuilderTest {

    /**
     * Teste la lecture du fichier de l'administrateur.
     */
    @Test
    public void creerAdminAvecFichier() {
        Admin admin = new AdminBuilder(new File("src/test/resources/admin/admin.yaml")).build();

        assertThat(admin.getName(), is("Admin"));
        assertThat(admin.getCode(), is("TEST-ADMIN"));
    }

    /**
     * Teste l'erreur levee quand le fichier n'existe pas.
     */
    @Test
    public void fichierAbsent() {
        AdminBuilder builder = new AdminBuilder(new File("src/test/resources/admin/absent.yaml"));

        assertThrows(UncheckedIOException.class, builder::build);
    }
}
