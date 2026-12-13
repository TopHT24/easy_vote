package vote.model;

/**
 * Pour l'election en preparation on prepare la liste des candidats, on ne vote pas encore.
 */
public class EtatPreparation implements EtatElection {

    @Override
    public boolean peutModifierCandidats() {
        return true;
    }

    @Override
    public boolean peutVoter() {
        return false;
    }

    @Override
    public boolean peutVoirResultats() {
        return false;
    }

    @Override
    public EtatElection suivant() {
        return new EtatOuverte();
    }

    @Override
    public String toString() {
        return "En preparation";
    }
}
