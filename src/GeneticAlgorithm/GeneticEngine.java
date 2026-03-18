package GeneticAlgorithm;

import Business.BusinessContext;

import java.util.*;

public class GeneticEngine {
    private final BusinessContext context;
    private final Fitness fitness;
    private final Selection selection;
    private final Crossover crossover;
    private final Mutation mutation;

    private final int populationSize;
    private final int generations;
    private final double mutationRate;
    private final int elitismCount;

    private final Random random = new Random();

    public GeneticEngine(
            BusinessContext context,
            Fitness fitness,
            Selection selection,
            Crossover crossover,
            Mutation mutation,
            int populationSize,
            int generations,
            double mutationRate,
            int elitismCount
    ) {
        this.context = context;
        this.fitness = fitness;
        this.selection = selection;
        this.crossover = crossover;
        this.mutation = mutation;
        this.populationSize = populationSize;
        this.generations = generations;
        this.mutationRate = mutationRate;
        this.elitismCount = elitismCount;
    }

    public Individual run() {
        Population population = initPopulation();
        evaluatePopulation(population);

        for (int gen = 0; gen < generations; gen++) {
            Population next = new Population();

            // TODO: elitism (להעתיק elitismCount הכי טובים ל-next)
            // TODO: ליצור ילדים עד populationSize:
            //   parent1 = selection.select(population)
            //   parent2 = selection.select(population)
            //   childChrom = crossover.crossover(parent1.chrom, parent2.chrom)
            //   mutation.mutate(childChrom)
            //   next.add(new Individual(childChrom))

            evaluatePopulation(next);
            population = next;
        }

        return population.getBest();
    }

    private Population initPopulation() {
        Population p = new Population();

        // TODO: ליצור populationSize Individuals רנדומליים חוקיים יחסית
        // טיפ: ליצור Chromosome ואז לשבץ מלצרים אקראיים לכל אירוע
        return p;
    }

    private void evaluatePopulation(Population population) {
        for (Individual ind : population.getIndividuals()) {
            double score = fitness.evaluate(ind);
            ind.setFitnessScore(score);
        }
    }
}


