package vote.controller;

import vote.auth.Role;
import vote.auth.StrategieAuth;

public class AuthController {
    private final StrategieAuth auth;

    public void AuthController(StrategieAuth auth) {
        this.auth = auth;
    }

    public Role connecter(final String code) {
        return auth.check(code);
    }
}
