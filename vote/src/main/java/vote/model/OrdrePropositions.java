package vote.model;

import java.util.List;

/**
 * Stratégie de Tri : candidats par ordre décroissant du nombre de propostions.
 */
public class OrdrePropositions implements StrategieTri {

    @Override
    public List<Candidate> trier(final List<Candidate> candidats) {
        candidats.sort((Candidate a, Candidate b) -> {
            int numProposalA = a.getProposals() == null ? 0 : a.getProposals().size();
            int numProposalB = b.getProposals() == null ? 0 : b.getProposals().size();

            return numProposalB - numProposalA;
        });

        return candidats;
    }

    @Override
    public String toString() {
        return "Quantité de propositions";
    }

}
