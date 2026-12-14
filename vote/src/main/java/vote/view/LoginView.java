package vote.view;

import vote.auth.Role;
import vote.controller.AuthController;
import vote.controller.VoteController;
import vote.model.VoteModel;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Fenetre de connexion : protege l'acces a la fenetre de vote (pattern Proxy).
 */
public class LoginView implements ShowView {
    private final Stage stage;
    private final VoteModel model;
    private final VoteController controller;
    private final Scene sceneConnexion;
    private ShowView jfxView;

    /**
     * @param stage la fenetre ou on affiche la connexion puis le vote.
     * @param model le modele transmis a la fenetre de vote.
     * @param controller le controleur transmis a la fenetre de vote.
     * @param authController le controleur qui verifie le code.
     */
    public LoginView(final Stage stage, final VoteModel model,
            final VoteController controller, final AuthController authController) {
        this.stage = stage;
        this.model = model;
        this.controller = controller;
        this.sceneConnexion = new Scene(new LoginPane(authController, this), 400, 150);
    }

    /** Affiche la connexion, ou la fenetre de vote si la personne est connectee. */
    @Override
    public void show() {
        if (jfxView == null) {
            stage.setTitle("Vote - Connexion");
            stage.setScene(sceneConnexion);
            stage.show();
        } else {
            jfxView.show();
        }
    }

    /**
     * Cree la fenetre qui correspond au role, puis l'affiche.
     *
     * @param role le role de la personne connectee.
     */
    public void ouvrirVue(final Role role) {
        if (role == Role.ADMIN) {
            jfxView = new JfxView(stage, 600, 800, model, controller, true);
        } else if (role == Role.ELECTEUR) {
            jfxView = new JfxView(stage, 400, 400, model, controller, false);
        }
        show();
    }
}
