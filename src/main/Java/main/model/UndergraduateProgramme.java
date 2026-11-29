package main.model;

import main.rules.ProgressionRule;
import main.rules.UndergraduateProgressionRule;

/**
 * Represents an undergraduate programme of study at UL.
 * <p>
 * It extends the Programme class and provides the duration, programme
 * type and progression rule specific to undergraduate programmes.
 *
 * @author Austin
 */
public class UndergraduateProgramme extends Programme {

    /**
     * Creates a new undergraduate programme.
     *
     * @param code       the unique code of the programme
     * @param title      the title of the programme
     * @param department the department offering the programme
     */
    public UndergraduateProgramme(String code, String title, String department) {
        super(code, title, department);
    }

    /**
     * Returns the duration of an undergraduate programme.
     *
     * @return 4, representing four years
     */
    @Override
    public int getDurationYears() {
        return 4;
    }

    /**
     * Returns the type of this programme.
     *
     * @return "UNDERGRAD"
     */
    @Override
    public String getType() {
        return "UNDERGRAD";
    }

    /**
     * Returns the progression rule for undergraduate programmes.
     *
     * @return a new UndergraduateProgressionRule
     */
    @Override
    public ProgressionRule getProgressionRule() {
        return new UndergraduateProgressionRule();
    }

}