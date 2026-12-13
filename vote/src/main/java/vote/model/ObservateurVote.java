package vote.model;

/**
 * Objet qui veut etre prevenu quand le modele change.
 */
public interface ObservateurVote {

    /**
     * Appelee par le modele quand ses donnees ont change.
     */
    void update();
}

