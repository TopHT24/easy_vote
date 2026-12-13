package vote.model;

import org.junit.jupiter.api.Test;

import java.io.File;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

/**
 * Teste la classe FabriqueModele.
 */
public class FabriqueModeleTest {

    /**
     * Teste pour s'assurer que le modèle crée les bonnes données.
     */
    @Test
    public void creerModelAvecDossiersCandidatsCitoyens() {

        FabriqueModele donneesModel = new FabriqueModele();

        VoteModel model = donneesModel.creerModele(new File("src/test/resources/candidats"),
                new File("src/test/resources/citoyens"));


        assertThat(model.getCandidats().size(), is(2));
        assertThat(model.getCitoyens().size(), is(5));


    }


}
