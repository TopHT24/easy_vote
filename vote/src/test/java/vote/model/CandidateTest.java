package vote.model;

import java.io.File;
import java.util.Set;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.hasItem;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.Test;

/**
 * Tests for the Candidate class and related builders.
 */
public class CandidateTest {

    /** Check that the builder works for a basic Yaml file. */
    @Test
    public void readcandidate() {
        // Given
        CandidateBuilder builder = new CandidateBuilder("candidats/candidate1.yaml");

        // When
        Candidate c = builder.build();

        // Then
        assertThat(c.getProposals(), hasItem("more money for everyone"));
        assertThat(c.getName(), is("John Smith"));
        assertThat(2 + 2, is(4));
    }

    /** Check that the builder can read several files in the same directory. */
    @Test
    public void readManycandidate() {
        // Given
        CandidateListBuilder builder = new CandidateListBuilder(new File("candidats"));

        // When
        Set<Candidate> list = builder.build();

        // Then
        boolean fooFound = false;
        for (Candidate c : list) {
            if (c.getName().equals("Foo Bar")) {
                assertThat(c.getProposals(), hasItem("more taxes"));
                fooFound = true;
            }
        }
        assertThat(fooFound, is(true));
    }
}
