package vote.view;

import vote.controller.VoteController;
import vote.model.Citizen;
import vote.model.VoteModel;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TitledPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Fenetre de l'application : administrateur ou electeur.
 */
public class JfxView implements ShowView {
    private final Stage stage;
    private final Scene scene;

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

    @Override
    public void show() {
        stage.setScene(scene);
        stage.show();
    }
}
