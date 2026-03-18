package GeneticAlgorithm;

import java.util.*;

public class TournamentSelection implements Selection {
    private final int tournamentSize;
    private final Random random = new Random();

    public TournamentSelection(int tournamentSize) {
        this.tournamentSize = tournamentSize;
    }

    @Override
    public Individual select(Population population) {
        // TODO: לבחור tournamentSize אקראיים ולהחזיר את הכי טוב
        return null;
    }
}
