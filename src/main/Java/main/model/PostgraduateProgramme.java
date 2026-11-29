package main.model;

import main.rules.PostgraduateProgressionRule;
import main.rules.ProgressionRule;

/**
 * Represents a postgraduate programme of study at UL.
 * <p>
 * It extends the Programme class and provides the duration, programme
 * type and progression rule specific to postgraduate programmes.
 *
 * @author Austin
 */
public class PostgraduateProgramme extends Programme {

    /**
     * Creates a new postgraduate programme.
     *
     * @param code       the unique code of the programme
     * @param title      the title of the programme
     * @param department the department offering the programme
     */
    public PostgraduateProgramme(String code, String title, String department) {
        super(code, title, department);
    }

    /**
     * Returns the duration of a postgraduate programme.
     *
     * @return 1, representing one year
     */
    @Override
    public int getDurationYears() {
        return 1;
    }

    /**
     * Returns the type of this programme.
     *
     * @return "POSTGRAD"
     */
    @Override
    public String getType() {
        return "POSTGRAD";
    }

    /**
     * Returns the progression rule for postgraduate programmes.
     *
     * @return a new PostgraduateProgressionRule
     */
    @Override
    public ProgressionRule getProgressionRule() {
        return new PostgraduateProgressionRule();
    }
}