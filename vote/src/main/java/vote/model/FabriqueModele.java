package vote.model;

import java.io.File;

/**
 * Fabrique le modele avec ses donnees de depart (pattern Fabrique).
 */
public class FabriqueModele {

    /**
     * @param dossierCandidats le dossier ou lire les fichiers .yaml.
     * @return un modele rempli avec les candidats et les citoyens.
     */
    public VoteModel creerModele(final File dossierCandidats, final File dossierCitoyen) {
        VoteModel model = new VoteModel();
        for (Candidate candidat : new CandidateListBuilder(dossierCandidats).build()) {
            model.ajouterCandidat(candidat);
        }

        for (Citizen citizen : new CitizenListBuilder(dossierCitoyen).build()) {
            model.ajouterCitoyen(citizen);
        }

        return model;
    }
}
