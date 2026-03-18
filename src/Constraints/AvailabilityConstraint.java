package Constraints;

import Business.BusinessContext;
import GeneticAlgorithm.Individual;

public class AvailabilityConstraint extends AbstractConstraint {
    public AvailabilityConstraint(BusinessContext context) { super(context); }

    @Override
    public boolean isSatisfied(Individual individual) {
        // TODO: כל waiter ששובץ לאירוע חייב להיות available באותו day
        return true;
    }

    @Override
    public String name() { return "AvailabilityConstraint"; }
}
