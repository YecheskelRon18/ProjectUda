package GeneticAlgorithm;

import java.util.*;

public class Population {
    private final List<Individual> individuals = new ArrayList<>();

    public List<Individual> getIndividuals() { return individuals; }

    public void add(Individual individual) { individuals.add(individual); }

    public int size() { return individuals.size(); }

    public Individual getBest() {
        // TODO: להחזיר Individual עם fitness הכי גבוה
        return null;
    }
}
