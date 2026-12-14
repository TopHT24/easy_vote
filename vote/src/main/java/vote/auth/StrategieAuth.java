package vote.auth;

/**
 * Facon de verifier l'identite d'une personne.
 */
public interface StrategieAuth {

    /**
     * @param code le code tape par la personne.
     * @return le role qui correspond au code.
     */
    Authorized check(String code);
}
