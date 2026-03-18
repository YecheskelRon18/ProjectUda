package GeneticAlgorithm;

import Business.BusinessContext;
import Constraints.Constraint;

import java.util.*;

public class Fitness {
    private final BusinessContext context;
    private final List<Constraint> constraints;

    public Fitness(BusinessContext context, List<Constraint> constraints) {
        this.context = context;
        this.constraints = constraints;
    }

    public BusinessContext getContext() { return context; }
    public List<Constraint> getConstraints() { return constraints; }

    public double evaluate(Individual individual) {
        // 1) בדיקת constraints
        for (Constraint c : constraints) {
            if (!c.isSatisfied(individual)) {
                // TODO: אתה יכול להחזיר penalty קשוח או 0 או מינוס גדול
                return -1_000_000;
            }
        }

        // 2) ניקוד איכות (לפי מה שתרצה: הוגנות, ניסיון, התאמת קיבולת וכו)
        // TODO: חשב fitness אמיתי
        return 0;
    }
}

