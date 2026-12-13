package vote.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;


/** L'ensemble des votes des citoyens : un vote par citoyen. */
public class EnsembleVotes {
    private final Map<Citizen, Candidate> votes = new HashMap<>();

    /** Enregistre le vote d'un citoyen. Un nouveau vote remplace l'ancien. */
    public void voter(final Citizen citoyen, final Candidate candidat) {
        votes.put(citoyen, candidat);
    }

    /** @return le candidat choisi par ce citoyen, ou null s'il n'a pas vote. */
    public Candidate getVoteDe(final Citizen citoyen) {
        return votes.get(citoyen);
    }

    /** @return le nombre de citoyens qui ont vote. */
    public int getNbVotes() {
        return votes.size();
    }

    /** @return le nombre de votes de chaque candidat (0 si aucun vote). */
    public Map<Candidate, Integer> getScores(final Set<Candidate> candidats) {
        Map<Candidate, Integer> scores = new LinkedHashMap<>();
        for (Candidate candidat : candidats) {
            scores.put(candidat, 0);
        }
        for (Candidate choisi : votes.values()) {
            scores.put(choisi, scores.get(choisi) + 1);
        }
        return scores;
    }


    /**
     * @return les candidats qui ont le meilleur score (ex aequo compris),
     *         ou un ensemble vide si personne n'a vote.
     */
    public Set<Candidate> getGagnants(final Set<Candidate> candidats) {
        Map<Candidate, Integer> scores = getScores(candidats);
        int meilleurScore = 0;
        for (int score : scores.values()) {
            if (score > meilleurScore) {
                meilleurScore = score;
            }
        }
        Set<Candidate> gagnants = new LinkedHashSet<>();
        if (meilleurScore == 0) {
            return gagnants;
        }
        for (Candidate candidat : scores.keySet()) {
            if (scores.get(candidat) == meilleurScore) {
                gagnants.add(candidat);
            }
        }
        return gagnants;
    }

    /**
     *
     * @param candidat : supprimé des votes enregistrés.
     */
    public void removeVote(final Candidate candidat) {
        Set<Citizen> votesToRemove = new HashSet<>();

        for (Map.Entry<Citizen, Candidate> element : votes.entrySet()) {
            if (element.getValue().equals(candidat)) {
                votesToRemove.add(element.getKey());
            }
        }

        votes.keySet().removeAll(votesToRemove);

    }
}
