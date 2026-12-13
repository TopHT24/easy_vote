package vote.model;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests des regles de vote du modele selon l'etat de l'election.
 */
public class ModeleEtatTest {

    private VoteModel model;
    private Candidate julie;
    private Citizen alice;

    @BeforeEach
    void setUp() {
        model = new VoteModel();
        julie = new Candidate("Julie");
        alice = new Citizen("Alice", "F", 22, "TEST-ALICE");
        model.ajouterCitoyen(alice);
    }
    /** En preparation, un vote est refuse. */
    @Test
    public void voteRefuseEnPreparation() {
        // Given
        model.ajouterCandidat(julie);

        // When
        model.voter(alice, julie);

        // Then
        assertThat(model.getNbVotes(), is(0));
    }

    /** Une fois l'election ouverte, le vote est enregistre. */
    @Test
    public void voteAccepteQuandOuverte() {
        // Given
        model.ajouterCandidat(julie);
        model.passerEtatSuivant();

        // When
        model.voter(alice, julie);

        // Then
        assertThat(model.getVoteDe(alice), is(julie));
    }

    /** Un vote est definitif : un deuxieme vote du meme citoyen est refuse. */
    @Test
    public void voteDefinitif() {
        // Given
        Candidate marc = new Candidate("Marc");
        model.ajouterCandidat(julie);
        model.ajouterCandidat(marc);
        model.passerEtatSuivant();

        // When
        model.voter(alice, julie);
        model.voter(alice, marc);

        // Then
        assertThat(model.getVoteDe(alice), is(julie));
    }
}
