package vote.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Donnees du vote : candidats, citoyens et votes. */
public class VoteModel {

    private final Set<Candidate> candidats = new LinkedHashSet<>();
    private final Set<Citizen> citoyens = new LinkedHashSet<>();
    private final EnsembleVotes votes = new EnsembleVotes();
    private final List<ObservateurVote> observateurs = new ArrayList<>();
    private List<Candidate> candidatsTries = new ArrayList<>();
    private final List<StrategieTri> trisDisponibles = new ArrayList<>();
    private StrategieTri strategieTri;
    private EtatElection etat = new EtatPreparation();
    private final Map<Citizen, Candidate> choixEnAttente = new HashMap<>();

    /**
     * Cree un modele vide avec les tris proposes.
     */
    public VoteModel() {
        trisDisponibles.add(new OrdreAlphabetique());
        trisDisponibles.add(new OrdreRandom());
        trisDisponibles.add(new OrdrePropositions());
        trisDisponibles.add(new PonderationPropositions());
        strategieTri = trisDisponibles.get(0);
    }

    /**
     * Inscrit un observateur qui sera prevenu a chaque changement.
     */
    public void ajouterObservateur(final ObservateurVote observateur) {
        observateurs.add(observateur);
    }

    private void notifierObservateurs() {
        for (ObservateurVote o : observateurs) {
            o.update();
        }
    }

    private void trierCandidats() {
        candidatsTries = strategieTri.trier(new ArrayList<>(candidats));
    }

    /** Ajoute un candidat si l'etat le permet et previent les vues. */
    public void ajouterCandidat(final Candidate candidat) {
        if (!etat.peutModifierCandidats()) {
            return;
        }
        candidats.add(candidat);
        trierCandidats();
        notifierObservateurs();
    }

    /** Enregistre le vote du citoyen si l'etat le permet et s'il n'a pas deja vote. */
    public void voter(final Citizen citoyen, final Candidate candidat) {
        if (!etat.peutVoter()) {
            return;
        }
        if (votes.getVoteDe(citoyen) != null) {
            return;
        }
        if (!citoyens.contains(citoyen)) {
            return;
        }
        votes.voter(citoyen, candidat);
        notifierObservateurs();
    }

    /** @return une copie de la liste des candidats. */
    public Set<Candidate> getCandidats() {
        return new LinkedHashSet<>(candidats);
    }

    /** Change la methode de tri, retrie et previent les vues. */
    public void choisirTri(final StrategieTri strategie) {
        strategieTri = strategie;
        trierCandidats();
        notifierObservateurs();
    }

    /** @return une copie des candidats dans l'ordre de la methode choisie. */
    public List<Candidate> getCandidatsTries() {
        return new ArrayList<>(candidatsTries);
    }

    /**
     * @return les candidats qui ont le meilleur score,
     * ou un ensemble vide si personne n'a vote.
     */
    public Set<Candidate> getGagnants() {
        return votes.getGagnants(candidats);
    }

    /** @return le nombre de votes de chaque candidat. */
    public Map<Candidate, Integer> getScores() {
        return votes.getScores(candidats);
    }

    /** Ajoute un citoyen qui a le droit de vote et previent les vues. */
    public void ajouterCitoyen(final Citizen citoyen) {
        int ageCitoyen = citoyen.getAge();
        if (ageCitoyen >= 18) {
            citoyens.add(citoyen);
            notifierObservateurs();
        }
    }

    /** @return une copie de la liste des citoyens. */
    public Set<Citizen> getCitoyens() {
        return new LinkedHashSet<>(citoyens);
    }

    /** @return le candidat choisi par ce citoyen ou null s'il n'a pas vote. */
    public Candidate getVoteDe(final Citizen citoyen) {
        return votes.getVoteDe(citoyen);
    }

    /** @return le nombre de citoyens qui ont vote. */
    public int getNbVotes() {
        return votes.getNbVotes();
    }

    /** Cree un candidat a partir du nom tape au clavier puis l'ajoute. */
    public void ajouterCandidatParNom(final String nom) {
        ajouterCandidat(new Candidate(nom));
    }

    /** @return le tri utilise en ce moment. */
    public StrategieTri getStrategieTri() {
        return strategieTri;
    }

    /** @return la liste des tris proposes. */
    public List<StrategieTri> getTrisDisponibles() {
        return new ArrayList<>(trisDisponibles);
    }

    /**
     *
     * @param candidat supprimé de la liste des candidats, votes également supprimés.
     */
    public void removeCandidate(final Candidate candidat) {
        if (!etat.peutModifierCandidats()) {
            return;
        }
        votes.removeVote(candidat);
        candidats.remove(candidat);
        trierCandidats();
        notifierObservateurs();
    }

    /** @return l'etat actuel de l'election. */
    public EtatElection getEtat() {
        return etat;
    }

    /** Passe l'election a l'etape suivante et previent les vues. */
    public void passerEtatSuivant() {
        etat = etat.suivant();
        notifierObservateurs();
    }

    /** Le citoyen coche un candidat, sans encore valider. */
    public void choisir(final Citizen citoyen, final Candidate candidat) {
        if (!etat.peutVoter() || votes.getVoteDe(citoyen) != null) {
            return;
        }
        choixEnAttente.put(citoyen, candidat);
        notifierObservateurs();
    }

    /** @return le candidat coche par ce citoyen, ou null s'il n'a rien coche. */
    public Candidate getChoixEnAttente(final Citizen citoyen) {
        return choixEnAttente.get(citoyen);
    }

    /** Le citoyen valide son choix : il devient un vote definitif. */
    public void valider(final Citizen citoyen) {
        Candidate choix = choixEnAttente.get(citoyen);
        if (choix != null) {
            voter(citoyen, choix);
        }
    }
}
