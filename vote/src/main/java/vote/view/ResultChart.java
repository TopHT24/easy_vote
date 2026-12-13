package vote.view;

import vote.model.Candidate;
import vote.model.ObservateurVote;
import vote.model.VoteModel;
import javafx.scene.Node;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.VBox;

import java.util.Map;

/**
 * Creation d'une représentation graphique des résultats.
 */
public class ResultChart extends VBox implements ObservateurVote {
    private final VoteModel model;

    /**
     *
     * @param model fournit les scores des candidates pour créer un graphe.
     */
    public ResultChart(final VoteModel model) {
        this.model = model;
        model.ajouterObservateur(this);
        update();
    }

    /**
     *
     * @param results : résultats du vote..
     * @return diagramme en bâtons.
     */
    public Node createChart(final Map<Candidate, Integer> results) {
        final CategoryAxis xAxis = new CategoryAxis();
        final NumberAxis yAxis = new NumberAxis();

        final BarChart<String, Number> bc =
                new BarChart<>(xAxis, yAxis);
        bc.setTitle("Vote Results");
        xAxis.setLabel("Candidates");
        yAxis.setLabel("Score");

        XYChart.Series series = new XYChart.Series();
        for (Map.Entry<Candidate, Integer> result : results.entrySet()) {
            series.getData().add(new XYChart.Data(result.getKey().getName(), result.getValue()));
        }

        bc.getData().addAll(series);

        return bc;
    }

    /**
     * Mise a jour du graphe en fonction des modifications des données.
     */
    @Override
    public void update() {
        getChildren().clear();
        if (!model.getEtat().peutVoirResultats()) {
            return;
        }
        Map<Candidate, Integer> scores = model.getScores();
        Node barChart = createChart(scores);
        getChildren().add(barChart);


    }

}
