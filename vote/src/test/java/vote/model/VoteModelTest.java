package vote.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.hamcrest.CoreMatchers.hasItem;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.nullValue;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

/**
 * Tests des comportements propres à la classe VoteModel.
 */
public class VoteModelTest {

    private VoteModel model;
    private ObservateurVote observateurVote;
    private StrategieTri tri;
    private Candidate obama;
    private Candidate nixon;
    private Citizen harry;

    @BeforeEach
    void setUp() {
        model = new VoteModel();
        tri = Mockito.mock(StrategieTri.class);
        observateurVote = Mockito.mock(ObservateurVote.class);
        obama = new Candidate("obama");
        nixon = new Candidate("nixon");
        harry = new Citizen("Harry", "M", 21, "TEST-HARRY");
    }

    /**
     * Ajoute deux candidats puis ouvre l'élection.
     */
    private void ouvrirElection() {
        model.ajouterCandidat(obama);
        model.ajouterCandidat(nixon);
        model.ajouterCitoyen(harry);
        model.passerEtatSuivant();

    }

    /**
     * Teste l'ajout d'un candidat pendant la préparation.
     */
    @Test
    public void ajouterCandidatEnPreparation() {
        model.ajouterObservateur(observateurVote);
        assertThat(model.getCandidats().size(), is(0));

        model.ajouterCandidat(obama);

        assertThat(model.getCandidats().size(), is(1));
        assertThat(model.getCandidats(), hasItem(obama));
        verify(observateurVote).update();
    }

    /**
     * Teste que l'ajout d'un candidat est ignoré quand l'élection est ouverte.
     */
    @Test
    public void ajouterCandidatIgnoreSiOuverte() {
        ouvrirElection();
        model.ajouterObservateur(observateurVote);

        model.ajouterCandidat(new Candidate("clinton"));

        assertThat(model.getCandidats(), is(Set.of(obama, nixon)));
        verify(observateurVote, never()).update();
    }

    /**
     * Teste l'ajout d'un candidat à partir de son nom.
     */
    @Test
    public void ajouterCandidatParNom() {
        model.ajouterCandidatParNom("obama");

        assertThat(model.getCandidats().size(), is(1));

        Candidate ajoute = model.getCandidatsTries().get(0);
        assertThat(ajoute.getName(), is("obama"));
    }

    /**
     * Teste la suppression d'un candidat pendant la préparation.
     */
    @Test
    public void supprimerCandidatEnPreparation() {
        model.ajouterCandidat(obama);
        model.ajouterCandidat(nixon);
        model.ajouterObservateur(observateurVote);

        model.removeCandidate(obama);

        assertThat(model.getCandidats(), is(Set.of(nixon)));
        verify(observateurVote).update();
    }

    /**
     * Teste que la suppression d'un candidat est ignorée quand l'élection est ouverte.
     */
    @Test
    public void supprimerCandidatIgnoreSiOuverte() {
        ouvrirElection();
        model.ajouterObservateur(observateurVote);

        model.removeCandidate(obama);

        assertThat(model.getCandidats(), is(Set.of(obama, nixon)));
        verify(observateurVote, never()).update();
    }

    /**
     * Teste que modifier l'ensemble renvoyé ne modifie pas les candidats du modèle.
     */
    @Test
    public void getCandidatsRenvoieUneCopie() {
        model.ajouterCandidat(obama);

        model.getCandidats().clear();

        assertThat(model.getCandidats(), is(Set.of(obama)));
    }

    /**
     * Teste qu'un vote est enregistré quand l'élection est ouverte.
     */
    @Test
    public void voterQuandElectionOuverte() {
        ouvrirElection();
        model.ajouterObservateur(observateurVote);

        model.voter(harry, obama);

        assertThat(model.getVoteDe(harry), is(obama));
        verify(observateurVote).update();
    }

    /**
     * Teste qu'un vote est ignoré pendant la préparation.
     */
    @Test
    public void voterIgnoreEnPreparation() {
        model.ajouterCandidat(obama);
        model.ajouterObservateur(observateurVote);

        model.voter(harry, obama);

        assertThat(model.getVoteDe(harry), is(nullValue()));
        assertThat(model.getNbVotes(), is(0));
        verify(observateurVote, never()).update();
    }

    /**
     * Teste qu'un vote est ignoré quand l'élection est clôturée.
     */
    @Test
    public void voterIgnoreSiCloturee() {
        ouvrirElection();
        model.passerEtatSuivant();
        model.ajouterObservateur(observateurVote);

        model.voter(harry, obama);

        assertThat(model.getVoteDe(harry), is(nullValue()));
        assertThat(model.getNbVotes(), is(0));
        verify(observateurVote, never()).update();
    }

    /**
     * Teste que le deuxième vote d'un citoyen est ignoré.
     */
    @Test
    public void deuxiemeVoteIgnore() {
        ouvrirElection();
        model.voter(harry, obama);
        model.ajouterObservateur(observateurVote);

        model.voter(harry, nixon);

        assertThat(model.getVoteDe(harry), is(obama));
        assertThat(model.getNbVotes(), is(1));
        verify(observateurVote, never()).update();
    }

    /**
     * Teste que les résultats du modèle correspondent aux votes enregistrés.
     */
    @Test
    public void resultatsCorrespondentAuxVotes() {
        ouvrirElection();

        model.voter(harry, obama);

        assertThat(model.getNbVotes(), is(1));
        assertThat(model.getScores(), is(Map.of(obama, 1, nixon, 0)));
        assertThat(model.getGagnants(), is(Set.of(obama)));
    }

    /**
     * Teste que choisir un tri l'applique aux candidats et prévient les observateurs.
     */
    @Test
    public void choisirTriTrieLesCandidats() {
        model.ajouterCandidat(obama);
        model.ajouterCandidat(nixon);
        model.ajouterObservateur(observateurVote);
        Mockito.when(tri.trier(List.of(obama, nixon))).thenReturn(List.of(obama, nixon));

        model.choisirTri(tri);

        assertThat(model.getStrategieTri(), is(tri));
        assertThat(model.getCandidatsTries(), is(List.of(obama, nixon)));
        verify(tri).trier(List.of(obama, nixon));
        verify(observateurVote).update();
    }

    /**
     * Teste que la liste est retriée après un ajout ou une suppression de candidat.
     */
    @Test
    public void candidatsRetriesApresModification() {
        model.ajouterCandidat(obama);
        model.ajouterCandidat(nixon);
        assertThat(model.getCandidatsTries(), is(List.of(nixon, obama)));

        model.removeCandidate(nixon);
        assertThat(model.getCandidatsTries(), is(List.of(obama)));
    }

    /**
     * Teste l'ajout d'un citoyen.
     */
    @Test
    public void ajouterCitoyen() {
        model.ajouterObservateur(observateurVote);
        Citizen harry = new Citizen("Harry", "M", 30, "TEST-HARRY");

        model.ajouterCitoyen(harry);

        assertThat(model.getCitoyens(), is(Set.of(harry)));
        assertThat(model.getCitoyens().size(), is(1));
        verify(observateurVote).update();
    }

    /**
     * Test pour ignorer les mineurs de la liste des citoyens pouvant voter.
     */
    @Test
    public void citoyenMineurIgnore() {
        Citizen thomas = new Citizen("Thomas", "M", 16, "TEST-THOMAS");
        model.ajouterCitoyen(thomas);
        assertThat(model.getCitoyens().size(), is(0));
    }

}
