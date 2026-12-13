package vote.controller;

import vote.model.Candidate;
import vote.model.Citizen;
import vote.model.StrategieTri;
import vote.model.VoteModel;

/** Transmet les actions de l'utilisateur au modele. */
public class VoteController {
    private final VoteModel model;

    /** Le controleur recoit le modele, cree dans start(). */
    public VoteController(final VoteModel model) {
        this.model = model;
    }

    /** Vote direct d'un citoyen pour un candidat. */
    public void voter(final Citizen citoyen, final Candidate candidat) {
        model.voter(citoyen, candidat);
    }

    /** L'utilisateur a tape un nom et clique sur "Add candidate". */
    public void ajouterCandidat(final String nom) {
        model.ajouterCandidatParNom(nom);
    }

    /** L'utilisateur a choisi un tri dans la liste deroulante. */
    public void choisirTri(final StrategieTri strategie) {
        model.choisirTri(strategie);
    }

    /** Suppression d'un candidat de la liste. */
    public void removeCandidate(final Candidate candidat) {
        model.removeCandidate(candidat);
    }

    /** L'administrateur passe l'election a l'etape suivante. */
    public void passerEtatSuivant() {
        model.passerEtatSuivant();
    }

    /** Un citoyen coche un candidat, sans encore valider. */
    public void choisir(final Citizen citoyen, final Candidate candidat) {
        model.choisir(citoyen, candidat);
    }

    /** Un citoyen clique sur "Valider mon vote". */
    public void valider(final Citizen citoyen) {
        model.valider(citoyen);
    }
}
