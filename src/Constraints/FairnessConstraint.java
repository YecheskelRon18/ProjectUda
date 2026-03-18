package Constraints;

import Business.BusinessContext;
import GeneticAlgorithm.Individual;

public class FairnessConstraint extends AbstractConstraint {
    public FairnessConstraint(BusinessContext context) { super(context); }

    @Override
    public boolean isSatisfied(Individual individual) {
        // TODO: הוגנות (למשל לאותו מלצר לא נותנים הרבה יותר משמרות מאחרים)
        return true;
    }

    @Override
    public String name() { return "FairnessConstraint"; }
}
