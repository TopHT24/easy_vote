package vote.auth;

import vote.model.Citizen;
import vote.model.VoteModel;

/**
 * Verifie un code avec celui de l'admin et ceux des citoyens.
 */
public class CodeAuth implements StrategieAuth {
    private final VoteModel model;
    private final String codeAdmin;

    /**
     * @param model le modele ou on lit les citoyens.
     * @param codeAdmin le code de l'administrateur.
     */
    public CodeAuth(final VoteModel model, final String codeAdmin) {
        this.model = model;
        this.codeAdmin = codeAdmin;
    }

    @Override
    public Role check(final String code) {
        if (code == null || code.isBlank()) {
            return Role.NOT_FOUND;
        }
        if (code.equals(codeAdmin)) {
            return Role.ADMIN;
        }

        for (Citizen electeur : model.getCitoyens()) {
            String codeCitoyen = electeur.getCode();

            if (code.equals(codeCitoyen)) {
                return Role.ELECTEUR;
            }
        }

        return Role.NOT_FOUND;
    }
}
