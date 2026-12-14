package vote.model;

/**
 * Administrateur de l'election.
 */
public class Admin {
    private final String name;
    private final String code;

    Admin(final String name, final String code) {
        this.name = name;
        this.code = code;
    }

    public String getName() {
        return this.name;
    }

    public String getCode() {
        return this.code;
    }
}
