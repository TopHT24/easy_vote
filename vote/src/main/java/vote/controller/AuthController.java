package vote.controller;

import vote.auth.Authorized;
import vote.auth.StrategieAuth;

/**
 * Transmet le code tape par l'utilisateur a la verification.
 */
public class AuthController {
    private final StrategieAuth auth;

    /**
     * @param auth la facon de verifier le code.
     */
    public AuthController(final StrategieAuth auth) {
        this.auth = auth;
    }

    /**
     * @param code le code tape par l'utilisateur.
     * @return le role de la personne qui se connecte.
     */
    public Authorized connecter(final String code) {
        return auth.check(code);
    }
}
