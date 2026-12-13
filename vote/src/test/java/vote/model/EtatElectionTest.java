package vote.model;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

/**
 * Tests des etats de l'election (pattern Etat).
 */
public class EtatElectionTest {

    /** En preparation : on peut modifier les candidats, mais pas encore voter. */
    @Test
    public void preparationPermetDeModifierLesCandidats() {
        EtatElection etat = new EtatPreparation();

        assertThat(etat.peutModifierCandidats(), is(true));
        assertThat(etat.peutVoter(), is(false));
    }

    /** Ouverte : on peut voter, mais les resultats restent caches. */
    @Test
    public void ouvertePermetDeVoter() {
        EtatElection etat = new EtatOuverte();

        assertThat(etat.peutVoter(), is(true));
        assertThat(etat.peutVoirResultats(), is(false));
    }

    /** Cloturee : on ne peut plus voter, et les resultats sont visibles. */
    @Test
    public void clotureeMontreLesResultats() {
        EtatElection etat = new EtatCloturee();

        assertThat(etat.peutVoter(), is(false));
        assertThat(etat.peutVoirResultats(), is(true));
    }
}
