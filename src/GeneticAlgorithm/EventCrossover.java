package GeneticAlgorithm;

import java.util.*;

public class EventCrossover implements Crossover {
    private final double crossoverRate;
    private final Random random = new Random();

    public EventCrossover(double crossoverRate) {
        this.crossoverRate = crossoverRate;
    }

    @Override
    public Chromosome crossover(Chromosome parent1, Chromosome parent2) {

        // אם לא מבצעים crossover – תחזיר עותק של אחד ההורים
        if (random.nextDouble() > crossoverRate) {
            return parent1.deepCopy();
        }

        Chromosome child = new Chromosome();

        // מעבר על כל האירועים בגנים של ההורה הראשון
        for (Integer eventId : parent1.getGenes().keySet()) {

            // בחר מאיזה הורה לקחת את רשימת המלצרים
            if (random.nextBoolean()) {
                child.setAssignedWaiters(eventId, parent1.getAssignedWaiters(eventId)
                );
            } else {
                child.setAssignedWaiters(
                        eventId,
                        parent2.getAssignedWaiters(eventId)
                );
            }
        }

        return child;
    }
}
