package GeneticAlgorithm;

import java.util.*;

public class SwapMutation implements Mutation {
    private final double mutationRate;
    private final Random random = new Random();

    public SwapMutation(double mutationRate) {
        this.mutationRate = mutationRate;
    }

    @Override
    public void mutate(Chromosome chromosome) {
        // TODO: לבחור 2 אירועים / 2 מלצרים ולהחליף ביניהם (או משהו דומה)
    }
}
