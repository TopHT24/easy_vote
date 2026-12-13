package vote.view;

import vote.model.Candidate;
import vote.model.ObservateurVote;
import vote.model.VoteModel;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Result section of the application.
 */
public class ResultPane extends VBox implements ObservateurVote {
    private final VoteModel model;

   /**
    * @param model le modele, ou on lit les resultats.
    */
    public ResultPane(final VoteModel model) {
        this.model = model;
        model.ajouterObservateur(this);
        update();
    }

    /** Le modele a change : on redessine les resultats en lisant le modele. */
    @Override
    public void update() {
        getChildren().clear();


        if (!model.getEtat().peutVoirResultats()) {
            getChildren().addAll(
                    new Label("Number of votes: " + model.getNbVotes()),
                    new Label("Resultats visibles apres la cloture du vote."));
            return;
        }
        Set<Candidate> gagnants = model.getGagnants();
        String texteGagnants;
        if (gagnants.isEmpty()) {
            texteGagnants = "(No vote, no winner yet)";
        } else {
            List<String> noms = new ArrayList<>();
            for (Candidate candidat : gagnants) {
                noms.add(candidat.getName());
            }
            texteGagnants = String.join(", ", noms);
        }

        Map<Candidate, Integer> scores = model.getScores();
        List<Candidate> parScore = new ArrayList<>(model.getCandidats());
        parScore.sort((a, b) -> scores.get(b) - scores.get(a));
        String texteScores = "";
        for (Candidate candidat : parScore) {
            texteScores += " - " + candidat.getName() + ": " + scores.get(candidat) + "\n";
        }

        getChildren().addAll(
                new Label("Number of votes: " + model.getNbVotes()),
                new Label("Winner(s): " + texteGagnants),
                new Label("Detailed Scores :\n" + texteScores));
    }

    


}
