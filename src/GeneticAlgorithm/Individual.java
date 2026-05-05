package GeneticAlgorithm;

import Business.MonthSchedule;

public class Individual {
    private MonthSchedule schedule;
    private double fitness;

    public Individual(MonthSchedule schedule) {
        this.schedule = schedule;
        this.fitness = 0.0;
    }

    public Individual(MonthSchedule schedule, double fitness) {
        this.schedule = schedule;
        this.fitness = fitness;
    }

    public MonthSchedule getSchedule() { return schedule; }
    public double getFitness() { return fitness; }
    public void setFitness(double fitness) { this.fitness = fitness; }

    public Individual deepCopy() {
        return new Individual(schedule.deepCopy(), fitness);
    }
}
