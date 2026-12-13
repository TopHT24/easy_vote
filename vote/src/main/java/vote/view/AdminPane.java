package vote.view;
import vote.controller.VoteController;
import vote.model.Candidate;
import vote.model.ObservateurVote;
import vote.model.StrategieTri;
import vote.model.VoteModel;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Admin Pane of the application.
 */
public class AdminPane extends VBox implements ObservateurVote {
    private final VoteModel model;
    private final VoteController controller;
    private final HBox listeCandidats = new HBox();
    private final ComboBox<StrategieTri> choixTri = new ComboBox<>();
    private final Label texteEtat = new Label();

    /**
     * @param model le modele ou on lit les candidats.
     * @param controller le controleur a qui on transmet les ajouts.
     */
    public AdminPane(final VoteModel model, final VoteController controller) {
        this.model = model;
        this.controller = controller;
        getChildren().addAll(texteEtat, creerBoutonEtape(), listeCandidats, 
                createNewCandidateWidget(), creerChoixTri());
        model.ajouterObservateur(this);
        update();
    }

    /**
     * Create the text field to enter a new candidate.
     */
    public Node createNewCandidateWidget() {
        HBox newCandidateBox = new HBox();
        Label labelCandidate = new Label("Name:");
        TextField textField = new TextField();
        Button submitButton = new Button("Add candidate");
        newCandidateBox.getChildren().addAll(labelCandidate, textField, submitButton);
        newCandidateBox.setSpacing(10);

        EventHandler<ActionEvent> candidateHandler = new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                String text = textField.getText().trim();
                if (text.equals("")) {
                    return; 
                }
                controller.ajouterCandidat(text);
                textField.setText("");
                textField.requestFocus();
            }
        };
        submitButton.setOnAction(candidateHandler);
        textField.setOnAction(candidateHandler);
        return newCandidateBox;
    }


    /**
     * @return la liste deroulante pour choisir le tri des candidats.
     */
    private ComboBox<StrategieTri> creerChoixTri() {
        choixTri.getItems().addAll(model.getTrisDisponibles());        
        choixTri.setOnAction(e -> controller.choisirTri(choixTri.getValue()));
        return choixTri;
    }


    /**
     * @return le bouton pour passer l'election a l'etape suivante.
     */
    private Button creerBoutonEtape() {
        Button boutonEtape = new Button("Etape suivante");
        boutonEtape.setOnAction(e -> controller.passerEtatSuivant());
        return boutonEtape;
    }

    /** Le modele a change : on reaffiche la liste des candidats. */
    @Override
    public void update() {
        boolean votesDispo = model.getEtat().peutVoter();
        boolean resultatsDispo = model.getEtat().peutVoirResultats();

        listeCandidats.getChildren().clear();
        HBox box = new HBox();

        box.setStyle("-fx-padding: 2;" + "-fx-border-style: solid inside;"
                + "-fx-border-width: 1;" + "-fx-border-insets: 5;"
                + "-fx-border-radius: 5;" + "-fx-border-color: black;");
        box.setAlignment(Pos.CENTER_LEFT);

        for (Candidate candidat : model.getCandidats()) {

            Button b = new Button("x");
            b.setOnAction(event -> controller.removeCandidate(candidat));
            box.getChildren().addAll(new Label(candidat.getName() + "  "), b);
        }

        listeCandidats.getChildren().add(box);

        choixTri.setValue(model.getStrategieTri());
        texteEtat.setText("Election : " + model.getEtat());
    }
   


}
