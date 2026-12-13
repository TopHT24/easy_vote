package vote.model;

/**
 * Election cloturee : on ne vote plus, les resultats sont visibles.
 */
public class EtatCloturee implements EtatElection {

    @Override
    public boolean peutModifierCandidats() {
        return false;
    }

    @Override
    public boolean peutVoter() {
        return false;
    }

    @Override
    public boolean peutVoirResultats() {
        return true;
    }

    @Override
    public EtatElection suivant() {
        return this;
    }

    @Override
    public String toString() {
        return "Cloturee";
    }
}
