package vote.view;

import vote.auth.Authorized;
import vote.auth.Role;
import vote.controller.AuthController;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;
import javafx.scene.layout.FlowPane;
import javafx.geometry.Orientation;

/**
 * Formulaire de connexion.
 */
public class LoginPane extends VBox {

    private final AuthController controller;
    private final LoginView loginView;
    private final Label erreur = new Label();

    /**
     * @param controller le controleur a qui on transmet le code.
     * @param loginView la fenetre a prevenir quand le code est bon.
     */
    public LoginPane(final AuthController controller, final LoginView loginView) {
        this.controller = controller;
        this.loginView = loginView;
        getChildren().addAll(createLogin(), erreur);
    }

    /**
     * @return le champ du code et le bouton pour se connecter.
     */
    public Node createLogin() {
        FlowPane login = new FlowPane();
        Label label = new Label("Enter your Code :");
        PasswordField field = new PasswordField();
        login.setAlignment(Pos.CENTER);
        login.setOrientation(Orientation.VERTICAL);
        login.setHgap(5);
        login.setVgap(5);

        EventHandler<ActionEvent> handleClick = new EventHandler<ActionEvent>() {
            @Override
            public void handle(final ActionEvent event) {
                String input = field.getText().trim();
                if (input.equals("")) {
                    return;
                }
                field.setText("");
                field.requestFocus();

                Authorized personne = controller.connecter(input);
                if (personne.getRole() == Role.NOT_FOUND) {
                    erreur.setText("Code incorrect.");
                } else {
                    erreur.setText("");
                    loginView.ouvrirVue(personne);
                }
            }
        };

        Button button = new Button();
        button.setText("ENTER");
        button.setOnAction(handleClick);

        login.getChildren().add(label);
        login.getChildren().add(field);
        login.getChildren().add(button);
        return login;
    }
}
