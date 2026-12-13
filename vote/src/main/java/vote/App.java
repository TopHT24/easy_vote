package vote;

import vote.controller.VoteController;
import vote.model.FabriqueModele;
import vote.model.VoteModel;
import vote.view.JfxView;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.File;

/**
 * Main class for the application (structure imposed by JavaFX).
 */
public class App extends Application {

    @Override
    public void start(final Stage stage) {
        VoteModel model = new FabriqueModele().creerModele(new File("candidats"),
                new File("citoyens"));
        VoteController controller = new VoteController(model);

        new JfxView(stage, 600, 800, model, controller, true).show();
        new JfxView(new Stage(), 400, 400, model, controller, false).show();
    }

    /**
     * A main method in case the user launches the application using
     * App as the main class.
     */
    public static void main(final String[] args) {
        Application.launch(args);
    }
}
