package GeneticAlgorithm;

import java.util.*;

public class Chromosome {
    // EventId -> List<WaiterId>
    private final Map<Integer, List<Integer>> genes = new HashMap<>();

    public Chromosome() {}

    public Chromosome(Map<Integer, List<Integer>> genes) {
        // deep copy
        for (var entry : genes.entrySet()) {
            this.genes.put(entry.getKey(), new ArrayList<>(entry.getValue()));
        }
    }

    public Map<Integer, List<Integer>> getGenes() { return genes; }

    public List<Integer> getAssignedWaiters(int eventId) {
        return genes.getOrDefault(eventId, new ArrayList<>());
    }

    public void setAssignedWaiters(int eventId, List<Integer> waiterIds) {
        genes.put(eventId, new ArrayList<>(waiterIds));
    }

    public void addWaiterToEvent(int eventId, int waiterId) {
        genes.computeIfAbsent(eventId, k -> new ArrayList<>()).add(waiterId);
    }

    public void removeWaiterFromEvent(int eventId, int waiterId) {
        List<Integer> list = genes.get(eventId);
        if (list == null) return;
        list.remove((Integer) waiterId);
    }

    public Chromosome deepCopy() {
        return new Chromosome(this.genes);
    }
}

