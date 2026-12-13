package vote.auth;

import vote.model.VoteModel;
import vote.model.Citizen;

public class CodeAuth implements StrategieAuth {
    private final VoteModel model;
    private final String codeAdmin;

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

            if(code.equals(codeCitoyen)) {
                return Role.ELECTEUR;
            }}
        
        return Role.NOT_FOUND;
    }


}