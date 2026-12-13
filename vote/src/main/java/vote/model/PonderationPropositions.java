package vote.model;

import java.util.HashMap;
import java.util.List;

/**
 * Strategie de tri : pondération des propositions.
 */
public class PonderationPropositions implements StrategieTri {
    private HashMap<String, Integer> valeurPropositions = new HashMap<>();
    private HashMap<Candidate, Integer> scoreCandidats = new HashMap<>();

    /**
     * Cette fonction donne un score aux propositions des candidats.
     */
    public void noterPropositions(final List<Candidate> candidats) {
        valeurPropositions.put("less taxes", 1);
        valeurPropositions.put("more money for everyone", 1);
        valeurPropositions.put("stop all wars", 2);


        for (Candidate candidat : candidats) {
            if (candidat.getProposals() == null) {
                scoreCandidats.put(candidat, -1);
                continue;
            }
            int score = 0;
            for (String proposal : candidat.getProposals()) {
                if (valeurPropositions.containsKey(proposal)) {
                    score += valeurPropositions.get(proposal);
                }

            }
            scoreCandidats.put(candidat, score);

        }
    }

    @Override
    public List<Candidate> trier(final List<Candidate> candidats) {
        noterPropositions(candidats);

        candidats.sort((Candidate a, Candidate b) -> {
            int scoreProposalA = scoreCandidats.get(a);
            int scoreProposalB = scoreCandidats.get(b);

            return scoreProposalB - scoreProposalA;
        });

        return candidats;
    }

    @Override
    public String toString() {
        return "Pertinence propositions";
    }

}
