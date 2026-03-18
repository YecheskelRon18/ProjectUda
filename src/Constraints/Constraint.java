// =========================
// package: Constraints
// =========================

package Constraints;

import GeneticAlgorithm.Individual;

public interface Constraint {
    boolean isSatisfied(Individual individual);
    String name();
}
