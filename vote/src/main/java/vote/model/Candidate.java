package vote.model;

import java.util.List;

/**
 * Candidate to the elections.
 */
public class Candidate {
    private final String name;
    private List<String> proposals;

    /**
     * Build a candidate from its name.
     *
     * You may add proposals later with setProposals().
     */
    public Candidate(final String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        String result = name;
        if (proposals != null) {
            result += " (" + String.join(", ", proposals) + ")";
        }
        return result;
    }

    public void setProposals(final List<String> proposals) {
        this.proposals = proposals;
    }

    public final List<String> getProposals() {
        return proposals;
    }
}
