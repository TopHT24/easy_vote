package vote.model;

/**
 * Election ouverte : les citoyens votent, les resultats sont caches.
 */
public class EtatOuverte implements EtatElection {

    @Override
    public boolean peutModifierCandidats() {
        return false;
    }

    @Override
    public boolean peutVoter() {
        return true;
    }

    @Override
    public boolean peutVoirResultats() {
        return false;
    }

    @Override
    public EtatElection suivant() {
        return new EtatCloturee();
    }

    @Override
    public String toString() {
        return "Ouverte";
    }
}
