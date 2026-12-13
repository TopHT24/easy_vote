package vote.model;

import java.util.Collections;
import java.util.List;

/**
 * Strategie de tri : les candidats dans un ordre aleatoire.
 */
public class OrdreRandom implements StrategieTri {

    @Override
    public List<Candidate> trier(final List<Candidate> candidats) {
        Collections.shuffle(candidats);
        return candidats;
    }

    @Override
    public String toString() {
        return "Random";
    }

}
