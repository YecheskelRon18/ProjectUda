package Constraints;

import Business.BusinessContext;

public abstract class AbstractConstraint implements Constraint {
    protected final BusinessContext context;

    protected AbstractConstraint(BusinessContext context) {
        this.context = context;
    }
}
