package Constraints;

import Business.BusinessContext;
import GeneticAlgorithm.Individual;

public class NoDoubleShiftConstraint extends AbstractConstraint {
    public NoDoubleShiftConstraint(BusinessContext context) { super(context); }

    @Override
    public boolean isSatisfied(Individual individual) {
        // TODO: waiter לא יכול להיות משובץ לשני אירועים באותו day
        return true;
    }

    @Override
    public String name() { return "NoDoubleShiftConstraint"; }
}


