package vote.model;

/**
 * Ce qui est permis a un moment donne de l'election.
 */
public interface EtatElection {

    /** @return vrai si on peut ajouter ou supprimer des candidats. */
    boolean peutModifierCandidats();

    /** @return vrai si les citoyens peuvent voter. */
    boolean peutVoter();

    /** @return vrai si les resultats peuvent etre affiches. */
    boolean peutVoirResultats();

    /** @return l'etat qui vient apres celui-ci. */
    EtatElection suivant();
}
