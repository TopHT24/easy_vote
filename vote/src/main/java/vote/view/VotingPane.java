package vote.view;

import vote.controller.VoteController;
import vote.model.Candidate;
import vote.model.Citizen;
import vote.model.ObservateurVote;
import vote.model.VoteModel;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Label;
import javafx.scene.control.TitledPane;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.VBox;

import java.util.List;

/**
 * Partie de la fenetre ou les citoyens votent.
 */
public class VotingPane extends VBox implements ObservateurVote {
    private final VoteModel model;
    private final VoteController controller;
    private final boolean lectureSeule;
    private final Citizen citoyenConnecte;

    /**
     * @param model le modele, ou on lit les citoyens et les candidats.
     * @param controller le controleur, a qui on transmet les votes.
     * @param lectureSeule vrai si cette fenetre peut seulement regarder les votes.
     */
    public VotingPane(final VoteModel model, final VoteController controller,
            final boolean lectureSeule, final Citizen citoyenConnecte) {
        this.model = model;
        this.controller = controller;
        this.lectureSeule = lectureSeule;
        this.citoyenConnecte = citoyenConnecte;
        model.ajouterObservateur(this);
        
        update();
    }

    /** Le modele a change : on redessine les boutons de vote de chaque citoyen. */
    @Override
    public void update() {
        getChildren().clear();

        if (lectureSeule && (model.getEtat().peutVoter() || model.getEtat().peutVoirResultats())) {

            getChildren().add(new Label("Vote en cours!"));
            
        }  else if (citoyenConnecte != null) {

            getChildren().add(creerBoutonsCitoyen(citoyenConnecte));

        } else {

            for (Citizen citoyen : model.getCitoyens()) {
                getChildren().add(creerBoutonsCitoyen(citoyen));
            }
        }
        
    }

    /**
     * @param citoyen le citoyen qui vote.
     * @return la boite de vote du citoyen, avec un bouton par candidat et un bouton Valider.
     */
    private TitledPane creerBoutonsCitoyen(final Citizen citoyen) {
        VBox boutons = new VBox();
        Candidate voteEnregistre = model.getVoteDe(citoyen);
        boolean peutVoter = voteEnregistre == null && model.getEtat().peutVoter();

        Candidate coche = null;
        if (peutVoter) {
            coche = model.getChoixEnAttente(citoyen);
        }
        if (voteEnregistre != null) {
            coche = voteEnregistre;
        }

        for (Candidate candidat : model.getCandidatsTries()) {
            Tooltip toolTip = new Tooltip();
            String propositionsCandidats = afficherPropositions(candidat);
            toolTip.setText(propositionsCandidats);

            RadioButton bouton = new RadioButton(candidat.toString());
            bouton.setSelected(candidat == coche);
            bouton.setDisable(!peutVoter);

            if (lectureSeule) {
                bouton.setDisable(true);
            }

            bouton.setOnAction(e -> controller.choisir(citoyen, candidat));
            bouton.setTooltip(toolTip);
            boutons.getChildren().add(bouton);
        }

        Button valider = new Button("Valider mon vote");
        valider.setDisable(!peutVoter || coche == null || lectureSeule);
        valider.setOnAction(e -> controller.valider(citoyen));
        boutons.getChildren().add(valider);

        return new TitledPane(citoyen.getName(), boutons);
    }

    /**
     * @param candidat le candidat dont on affiche les propositions.
     * @return le texte du tooltip listant les propositions du candidat.
     */
    String afficherPropositions(final Candidate candidat) {
        List<String> propositions = candidat.getProposals();
        if (propositions == null || propositions.isEmpty()) {
            return "Propositions " + candidat.getName() + " : aucune";
        }
        return "Propositions " + candidat.getName() + " : " + String.join(", ", propositions);
    }
}
