package vote.controller;


import vote.model.Citizen;
import vote.model.VoteModel;
import vote.model.Candidate;
import vote.model.StrategieTri;
import vote.model.OrdrePropositions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;


class VoteControllerTest {
    private VoteModel model;
    private VoteController controller;
    private Citizen alice;

    @BeforeEach
    void setup() {
        model = mock(VoteModel.class);
        controller = new VoteController(model);
        alice = mock(Citizen.class);
    }

    @Test
    void voter() {
        Candidate nixon = mock(Candidate.class);

        controller.voter(alice, nixon);
        verify(model).voter(alice, nixon);
    }

    @Test
    void ajouterCandidat() {
        controller.ajouterCandidat("obama");

        verify(model).ajouterCandidatParNom("obama");
    }

    @Test
    void choisirTri() {
        StrategieTri tri = new OrdrePropositions();
        controller.choisirTri(tri);
        verify(model).choisirTri(tri);
    }

    @Test
    void removeCandidate() {
        Candidate nixon = new Candidate("nixon");
        controller.removeCandidate(nixon);
        verify(model).removeCandidate(nixon);
    }

    @Test
    void passerEtatSuivant() {
        controller.passerEtatSuivant();
        verify(model).passerEtatSuivant();
    }
}
