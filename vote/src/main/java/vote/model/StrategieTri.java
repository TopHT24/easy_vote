package vote.model;

import java.util.List;

/**
 * Une facon de trier les candidats : pattern Strategie.
 */
public interface StrategieTri {

    /**
     * @param candidats les candidats a trier
     * @return les candidats dans l'ordre de cette strategie.
     */
    List<Candidate> trier(List<Candidate> candidats);


}
