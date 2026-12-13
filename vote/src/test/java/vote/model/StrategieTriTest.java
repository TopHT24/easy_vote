package vote.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

/**
 * Tests pour les stratégies de tri.
 */
public class StrategieTriTest {

    private Candidate obama;
    private Candidate clinton;
    private Candidate nixon;

    @BeforeEach
    void setUp() {
        obama = new Candidate("Obama");
        clinton = new Candidate("Clinton");
        nixon = new Candidate("Nixon");
    }

    /**
     * Teste le tri des candidats par ordre alphabétique.
     */
    @Test
    public void trierParOrdreAlphabetique() {
        List<Candidate> candidats = new ArrayList<>();
        candidats.add(obama);
        candidats.add(clinton);
        candidats.add(nixon);

        StrategieTri ordre = new OrdreAlphabetique();

        ordre.trier(candidats);

        assertThat(candidats.get(0), is(clinton));
        assertThat(candidats.get(1), is(nixon));
        assertThat(candidats.get(2), is(obama));

    }

    /**
     * Teste le nom affiché de la stratégie alphabétique.
     */
    @Test
    public void afficherAlphabetique() {
        StrategieTri ordre = new OrdreAlphabetique();

        assertThat(ordre.toString(), is("Alphabetique"));
    }

    /**
     * Teste le tri des candidats par ordre aléatoire.
     */
    @Test
    public void trierParOrdreRandom() {
        List<Candidate> listeDeDepart = new ArrayList<>();
        listeDeDepart.add(obama);
        listeDeDepart.add(clinton);
        listeDeDepart.add(nixon);
        List<Candidate> listeFinale = new ArrayList<>(listeDeDepart);

        StrategieTri ordre = new OrdreRandom();

        boolean ordreChange = false;
        for (int essai = 0; essai < 30; essai++) {
            ordre.trier(listeFinale);
            if (!listeDeDepart.equals(listeFinale)) {
                ordreChange = true;
                break;
            }
        }

        assertThat(ordreChange, is(true));
    }

    /**
     * Teste le nom affiché de la stratégie aléatoire.
     */
    @Test
    public void afficherRandom() {
        StrategieTri ordre = new OrdreRandom();

        assertThat(ordre.toString(), is("Random"));
    }

    /**
     * Teste le tri des candidats en fonction du nombre de propositions.
     */
    @Test
    public void triageOrdreDecroissantPropositions() {
        obama.setProposals(List.of("a"));
        clinton.setProposals(List.of("a", "b", "c"));
        nixon.setProposals(List.of("a", "b"));

        List<Candidate> candidats = new ArrayList<>(List.of(obama, clinton, nixon));

        new OrdrePropositions().trier(candidats);

        assertThat(candidats.get(0), is(clinton));
        assertThat(candidats.get(1), is(nixon));
        assertThat(candidats.get(2), is(obama));

    }

    /**
     * Teste qu'un candidat sans propositions finisse dernier du tri par nombre de propositions.
     */
    @Test
    public void candidatSansPropositionsEnDernier() {
        clinton.setProposals(List.of("a"));

        List<Candidate> candidats = new ArrayList<>(List.of(obama, clinton));

        new OrdrePropositions().trier(candidats);

        assertThat(candidats.get(0), is(clinton));
        assertThat(candidats.get(1), is(obama));
    }

    /**
     * Teste le nom affiché de la stratégie par nombre de propositions.
     */
    @Test
    public void afficherMethodeQuantiteDePropositions() {
        StrategieTri ordre = new OrdrePropositions();

        assertThat(ordre.toString(), is("Quantité de propositions"));
    }

    /**
     * Teste le tri des candidats en fonction du score de leurs propositions.
     */
    @Test
    public void triageParPonderationPropositions() {
        obama.setProposals(List.of("less taxes", "more taxes", "free pizza"));
        clinton.setProposals(List.of("less taxes", "more money for everyone", "stop all wars"));
        nixon.setProposals(List.of("stop all wars"));

        List<Candidate> candidats = new ArrayList<>(List.of(obama, nixon, clinton));

        new PonderationPropositions().trier(candidats);

        assertThat(candidats.get(0), is(clinton));
        assertThat(candidats.get(1), is(nixon));
        assertThat(candidats.get(2), is(obama));
    }

    /**
     * Teste le triage si les candidats n'ont pas de propositions dites "pertinentes".
     */
    @Test
    public void propositionsPondereesAbsentes() {
        obama.setProposals(List.of("more taxes", "free pizza"));
        clinton.setProposals(List.of("less taxes"));

        List<Candidate> candidats = new ArrayList<>(List.of(obama, clinton));

        new PonderationPropositions().trier(candidats);

        assertThat(candidats.get(0), is(clinton));
        assertThat(candidats.get(1), is(obama));
    }

    /**
     * Teste qu'un candidat sans propositions passe derrière un candidat avec une liste vide.
     */
    @Test
    public void sansPropositionsDerriereListeVide() {
        clinton.setProposals(List.of());

        List<Candidate> candidats = new ArrayList<>(List.of(obama, clinton));

        new PonderationPropositions().trier(candidats);

        assertThat(candidats.get(0), is(clinton));
        assertThat(candidats.get(1), is(obama));
    }

    /**
     * Teste que le score est recalculé quand les propositions d'un candidat changent.
     */
    @Test
    public void ponderationRecalculeeApresChangement() {
        obama.setProposals(List.of("stop all wars"));
        clinton.setProposals(List.of("less taxes"));

        List<Candidate> candidats = new ArrayList<>(List.of(obama, clinton));
        PonderationPropositions ordre = new PonderationPropositions();

        ordre.trier(candidats);
        clinton.setProposals(List.of("stop all wars", "less taxes"));
        ordre.trier(candidats);

        assertThat(candidats.get(0), is(clinton));
        assertThat(candidats.get(1), is(obama));
    }

    /**
     * Teste le nom affiché de la stratégie par pondération des propositions.
     */
    @Test
    public void afficherMethodePonderation() {
        StrategieTri ordre = new PonderationPropositions();

        assertThat(ordre.toString(), is("Pertinence propositions"));
    }
}
