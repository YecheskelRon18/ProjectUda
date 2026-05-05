package GeneticAlgorithm;

import Business.BusinessContext;
import Business.Event;
import Business.MonthSchedule;
import Business.Waiter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GeneticEngine {
    private BusinessContext context;
    private Fitness fitnessCalculator;
    private int populationSize;
    private int maxGenerations;
    private double crossoverRate;
    private double mutationRate;
    private int tournamentSize;
    private Random random;

    public GeneticEngine(BusinessContext context, Fitness fitnessCalculator,
                         int populationSize, int maxGenerations,
                         double crossoverRate, double mutationRate, int tournamentSize) {
        this.context = context;
        this.fitnessCalculator = fitnessCalculator;
        this.populationSize = populationSize;
        this.maxGenerations = maxGenerations;
        this.crossoverRate = crossoverRate;
        this.mutationRate = mutationRate;
        this.tournamentSize = tournamentSize;
        this.random = new Random();
    }

    public Individual run() {
        List<Individual> population = initializePopulation(populationSize);
        evaluatePopulation(population);

        Individual bestSoFar = getBestIndividual(population).deepCopy();

        for (int gen = 0; gen < maxGenerations; gen++) {
            if (bestSoFar.getFitness() >= 1.0) break;

            List<Individual> nextGeneration = new ArrayList<>();
            nextGeneration.add(bestSoFar.deepCopy()); // Elitism

            while (nextGeneration.size() < populationSize) {
                Individual p1 = selectParent(population);
                Individual p2 = selectParent(population);

                MonthSchedule childSchedule;
                if (random.nextDouble() < crossoverRate) {
                    childSchedule = crossover(p1, p2);
                } else {
                    childSchedule = p1.getSchedule().deepCopy();
                }

                mutate(childSchedule);
                nextGeneration.add(new Individual(childSchedule));
            }

            population = nextGeneration;
            evaluatePopulation(population);

            Individual currentBest = getBestIndividual(population);
            if (currentBest.getFitness() > bestSoFar.getFitness()) {
                bestSoFar = currentBest.deepCopy();
            }
        }
        return bestSoFar;
    }

    private List<Individual> initializePopulation(int size) {
        List<Individual> pop = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            pop.add(new Individual(createRandomSchedule()));
        }
        return pop;
    }

    private MonthSchedule createRandomSchedule() {
        MonthSchedule schedule = new MonthSchedule();
        List<Waiter> allWaiters = context.getWaiters();
        if (allWaiters.isEmpty()) return schedule;

        for (Event event : context.getEvents()) {
            for (int i = 0; i < event.getRequiredWaiters(); i++) {
                Waiter w = allWaiters.get(random.nextInt(allWaiters.size()));
                schedule.assignWaiterToEvent(event, w);
            }
        }
        return schedule;
    }

    private Individual selectParent(List<Individual> population) {
        Individual best = null;
        for (int i = 0; i < tournamentSize; i++) {
            Individual contestant = population.get(random.nextInt(population.size()));
            if (best == null || contestant.getFitness() > best.getFitness()) {
                best = contestant;
            }
        }
        return best;
    }

    private MonthSchedule crossover(Individual parent1, Individual parent2) {
        MonthSchedule child = new MonthSchedule();
        for (Event event : context.getEvents()) {
            List<Waiter> assignments = random.nextBoolean()
                    ? parent1.getSchedule().getAssignedWaiters(event)
                    : parent2.getSchedule().getAssignedWaiters(event);
            for (Waiter w : assignments) {
                child.assignWaiterToEvent(event, w);
            }
        }
        return child;
    }

    private void mutate(MonthSchedule schedule) {
        for (Event event : context.getEvents()) {
            if (random.nextDouble() < mutationRate) {
                List<Waiter> assigned = schedule.getAssignedWaiters(event);
                if (!assigned.isEmpty()) {
                    Waiter oldWaiter = assigned.get(random.nextInt(assigned.size()));
                    Waiter newWaiter = context.getWaiters().get(random.nextInt(context.getNumberOfWaiters()));
                    schedule.removeWaiterFromEvent(event, oldWaiter);
                    schedule.assignWaiterToEvent(event, newWaiter);
                }
            }
        }
    }

    private void evaluatePopulation(List<Individual> population) {
        for (Individual ind : population) {
            fitnessCalculator.calculateFitness(ind, context);
        }
    }

    private Individual getBestIndividual(List<Individual> population) {
        if (population.isEmpty()) return null;
        Individual best = population.get(0);
        for (Individual ind : population) {
            if (ind.getFitness() > best.getFitness()) {
                best = ind;
            }
        }
        return best;
    }
}
