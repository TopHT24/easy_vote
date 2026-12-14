package vote.auth;

import vote.model.Citizen;

/** Personne connectee : son role et, si c'est un electeur, l'objet citoyen. */
public class Authorized {
    private final Role role;
    private final Citizen citizen;

    /** @param citizen le citoyen connecte, ou null si ce n'est pas un electeur. */
    public Authorized(final Role role, final Citizen citizen) {
        this.role = role;
        this.citizen = citizen;
    }

    public Role getRole() {
        return role;
    }

    public Citizen getCitizen() {
        return citizen;
    }
}
