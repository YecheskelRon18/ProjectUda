package GeneticAlgorithm;

public class Individual {
    private Chromosome chromosome;
    private double fitnessScore;

    public Individual(Chromosome chromosome) {
        this.chromosome = chromosome;
        this.fitnessScore = -1;
    }

    public Chromosome getChromosome() { return chromosome; }
    public void setChromosome(Chromosome chromosome) { this.chromosome = chromosome; }

    public double getFitnessScore() { return fitnessScore; }
    public void setFitnessScore(double fitnessScore) { this.fitnessScore = fitnessScore; }
}

