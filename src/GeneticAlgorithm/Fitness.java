package GeneticAlgorithm;

import Business.BusinessContext;
import Business.MonthSchedule;
import Constraints.Constraints;

public class Fitness {
    private Constraints constraints;

    public Fitness(Constraints constraints) {
        this.constraints = constraints;
    }

    public double calculateFitness(Individual individual, BusinessContext context) {
        MonthSchedule schedule = individual.getSchedule();
        int totalPenalty = constraints.calculateTotalPenalty(schedule, context);
        
        double fitness = 1.0 / (1.0 + totalPenalty);
        individual.setFitness(fitness);
        return fitness;
    }
}
