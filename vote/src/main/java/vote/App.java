package vote;

import vote.auth.CodeAuth;
import vote.auth.StrategieAuth;
import vote.controller.AuthController;
import vote.controller.VoteController;
import vote.model.Admin;
import vote.model.AdminBuilder;
import vote.model.FabriqueModele;
import vote.model.VoteModel;
import vote.view.LoginView;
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

        Admin admin = new AdminBuilder(new File("admin/admin.yaml")).build();
        StrategieAuth auth = new CodeAuth(model, admin.getCode());
        AuthController authController = new AuthController(auth);

        new LoginView(stage, model, controller, authController).show();
        new LoginView(new Stage(), model, controller, authController).show();
    }

    /**
     * A main method in case the user launches the application using
     * App as the main class.
     */
    public static void main(final String[] args) {
        Application.launch(args);
    }
}
