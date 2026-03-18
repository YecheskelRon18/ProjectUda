package Constraints;

import Business.BusinessContext;
import GeneticAlgorithm.Individual;

public class ExperienceConstraint extends AbstractConstraint {
    public ExperienceConstraint(BusinessContext context) { super(context); }

    @Override
    public boolean isSatisfied(Individual individual) {
        // TODO: דרישת ניסיון (לפי מה שהחלטת: מינימום ממוצע/מנהל/וכו)
        return true;
    }

    @Override
    public String name() { return "ExperienceConstraint"; }
}
