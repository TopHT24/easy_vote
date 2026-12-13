package vote.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.Set;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.core.IsNull.nullValue;
import static org.mockito.Mockito.mock;

/**
 * Cette classe sert à tester les comportements de la classe EnsembleVotes.
 */
public class EnsembleVotesTest {

    private EnsembleVotes votes;
    private Candidate donald;
    private Candidate john;
    private Candidate putnik;
    private Set<Candidate> candidats;
    private Citizen miriam;
    private Citizen rony;
    private Citizen chang;
    private  Citizen bob;
    @BeforeEach
    void setUp() {
        votes = new EnsembleVotes();
        donald = mock(Candidate.class);
        john = mock(Candidate.class);
        putnik = mock(Candidate.class);
        candidats = Set.of(donald, john, putnik);
        miriam = mock(Citizen.class);
        rony = mock(Citizen.class);
        chang = mock(Citizen.class);
        bob = mock(Citizen.class);
    }


    /**
     * Test du comportement de l'appli lorse qu'un utilisateur vote.
     */
    @Test
    public void voteEnregistre() {
        votes.voter(rony, donald);

        assertThat(votes.getVoteDe(rony), is(donald));
        assertThat(votes.getNbVotes(), is(1));

    }

    /**
     * Test servant à assurer qu'un utilisateur ne vote qu'une fois.
     */
    @Test
    public void unSeulVoteParCitoyen() {
        Candidate nixon = new Candidate("Nixon");
        Candidate washington = new Candidate("Washington");

        votes.voter(miriam, nixon);
        votes.voter(miriam, washington);

        assertThat(votes.getVoteDe(miriam), is(washington));

    }

    /**
     * Test des scores attribués aux candidats apès vote.
     */
    @Test
    public void trouverLesScores() {
        votes.voter(rony, john);
        votes.voter(miriam, john);
        votes.voter(bob, putnik);

        Map<Candidate, Integer> scores = votes.getScores(candidats);

        assertThat(scores.get(donald), is(0));
        assertThat(scores.get(john), is(2));
        assertThat(scores.get(putnik), is(1));


    }

    /**
     * Teste le cas où il n'y a qu'un gagnant.
     */
    @Test
    public void trouverLeGagnant() {
        votes.voter(rony, john);
        votes.voter(miriam, john);
        votes.voter(chang, putnik);

        Set<Candidate> gagnant = votes.getGagnants(candidats);

        assertThat(gagnant, is(Set.of(john)));


    }

    /**
     * Teste le cas où les gagnants ont des scores identiques.
     */
    @Test
    public void trouverLesGagnants() {
        votes.voter(rony, john);
        votes.voter(miriam, putnik);
        votes.voter(new Citizen("Wu", "M", 41, "TEST-WU"), john);
        votes.voter(chang, putnik);
        votes.voter(new Citizen("Bob", "M", 43, "TEST-BOB"), donald);

        Set<Candidate> gagnant = votes.getGagnants(candidats);

        assertThat(gagnant, is(Set.of(john, putnik)));
    }


    /**
     * Teste le cas où personne n'a voté.
     */
    @Test
    public void aucunVoteAucunGagnant() {
        Set<Candidate> gagnants = votes.getGagnants(candidats);

        assertThat(gagnants.size(), is(0));

    }


    /**
     * Teste le comportement de l'appli lors de la supression d'un candidat.
     */
    @Test
    public void supprimerVote() {
        votes.voter(rony, john);
        votes.voter(miriam, putnik);
        votes.voter(chang, john);
        votes.voter(bob, putnik);


        votes.removeVote(john);

        assertThat(votes.getVoteDe(miriam), is(putnik));
        assertThat(votes.getVoteDe(bob), is(putnik));
        assertThat(votes.getVoteDe(rony), is(nullValue()));
        assertThat(votes.getVoteDe(chang), is(nullValue()));


    }


    /**
     * Teste le comportement de l'appli lors de la supression d'un candidat qui n'est pas voté.
     */
    @Test
    public void retirerCandidatSansVoteNeChangeRien() {
        votes.voter(rony, john);
        votes.voter(miriam, putnik);

        votes.removeVote(donald);

        assertThat(votes.getNbVotes(), is(2));
        assertThat(votes.getVoteDe(rony), is(john));
        assertThat(votes.getVoteDe(miriam), is(putnik));
    }


    /**
     * Teste le cas où un citoyen n'a pas encore voté.
     */
    @Test
    public void citoyenSansVote() {
        votes.voter(miriam, john);

        assertThat(votes.getVoteDe(rony), is(nullValue()));
    }

}
