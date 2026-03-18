package Constraints;

import Business.BusinessContext;
import GeneticAlgorithm.Individual;

public class MinWaitersConstraint extends AbstractConstraint {
    public MinWaitersConstraint(BusinessContext context) { super(context); }

    @Override
    public boolean isSatisfied(Individual individual) {
        // TODO: לכל אירוע שובצו לפחות workersNeeded
        return true;
    }

    @Override
    public String name() { return "MinWaitersConstraint"; }
}
