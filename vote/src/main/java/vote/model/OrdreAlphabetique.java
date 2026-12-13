package vote.model;

import java.util.Comparator;
import java.util.List;

/**
 * Strategie de tri : les candidats par ordre alphabetique.
 */
public class OrdreAlphabetique implements StrategieTri {

    @Override
    public List<Candidate> trier(final List<Candidate> candidats) {
        candidats.sort(Comparator.comparing(candidat -> candidat.getName()));
        return candidats;
    }

    @Override
    public String toString() {
        return "Alphabetique";
    }


}
