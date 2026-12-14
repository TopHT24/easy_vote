package vote.view;

import vote.controller.VoteController;
import vote.model.Citizen;
import vote.model.VoteModel;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

/**
 * Fenetre de l'application : administrateur ou electeur.
 */
public class JfxView implements ShowView {
    private final Stage stage;
    private final Scene scene;
    private final Button deconnexion = new Button("Se deconnecter");


    /**
     * Cree une fenetre de l'application.
     *
     * @param administrateur vrai pour la fenetre de l'administrateur, faux pour l'electeur.
     */
    public JfxView(final Stage stage, final int width, final int height,
            final VoteModel model, final VoteController controller,
            final boolean administrateur, final Citizen citizen) {
        this.stage = stage;

        VBox root = new VBox();

        HBox barre = new HBox(deconnexion);
        barre.setAlignment(Pos.CENTER_RIGHT);
        barre.setPadding(new Insets(5));
        root.getChildren().add(barre);

        if (administrateur) {
            stage.setTitle("Vote - Administrateur");
            root.getChildren().add(new TitledPane("Administration",
                    new AdminPane(model, controller)));
        } else {
            stage.setTitle("Vote - Electeur");
        }
        root.getChildren().addAll(
                new TitledPane("Voting", new VotingPane(
                    model, controller, administrateur, citizen)
                ),
                new TitledPane("Results", new ResultPane(model)),
                new TitledPane("Results Chart", new ResultChart(model)));

        ScrollPane scrollPane = new ScrollPane(root);
        scrollPane.setFitToWidth(true);
        scene = new Scene(scrollPane, width, height);
    }

    /**
     * @param action ce qu'il faut faire quand la personne se deconnecte.
     */
    public void setOnDeconnexion(final Runnable action) {
        deconnexion.setOnAction(e -> action.run());
    }

    @Override
    public void show() {
        stage.setScene(scene);
        stage.show();
    }
}
