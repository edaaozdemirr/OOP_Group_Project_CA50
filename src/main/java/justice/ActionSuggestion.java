
package justice;

public class ActionSuggestion implements Summarizable {

    // Assessment information
    private String problem;
    private String personAction;
    private String problemFrequency;
    private boolean immediateDanger;
    private boolean personWillingToCommunicate;
    private String urgencyLevel;

    // Assessment results
    private int totalScore;
    private String decisionResult;

    // Constructor
    public ActionSuggestion() {

        problem = "";
        personAction = "";
        problemFrequency = "";
        immediateDanger = false;
        personWillingToCommunicate = false;
        urgencyLevel = "";

        totalScore = 0;
        decisionResult = "";
    }

    // Store the answers received from ActionGUI
    public void setValues(
            String problem,
            String personAction,
            String problemFrequency,
            boolean immediateDanger,
            boolean personWillingToCommunicate,
            String urgencyLevel) {

        this.problem = problem.toLowerCase().replace(" ", "_");
        this.personAction = personAction.toLowerCase();

        this.problemFrequency = problemFrequency.toLowerCase()
                .replace(" ", "_");

        this.immediateDanger = immediateDanger;
        this.personWillingToCommunicate = personWillingToCommunicate;
        this.urgencyLevel = urgencyLevel.toLowerCase();

        // Correct spelling variation
        if (this.problem.equals("harrasment")) {
            this.problem = "harassment";
        }
    }

    // Calculate the assessment score
    public void calculateAssessment() {

        totalScore = 0;

        // 1. Check the type of problem
        if (problem.equals("fight")
                || problem.equals("discrimination")
                || problem.equals("harassment")
                || problem.equals("human_rights_violation")) {

            totalScore -= 1;

        } else if (problem.equals("minor_disagreement")
                || problem.equals("misunderstanding")
                || problem.equals("accidental_damage")
                || problem.equals("roommate_disagreement")) {

            totalScore += 1;
        }

        // 2. Check the person's action
        if (personAction.equals("physical")) {

            totalScore -= 1;

        } else if (personAction.equals("none")) {

            totalScore += 1;
        }

        // 3. Check how frequently the problem happens
        if (problemFrequency.equals("one_time")) {

            totalScore += 1;

        } else if (problemFrequency.equals("ongoing")
                || problemFrequency.equals("repeated")) {

            totalScore -= 1;
        }

        // 4. Check willingness to communicate
        if (personWillingToCommunicate) {

            totalScore += 1;

        } else {

            totalScore -= 1;
        }

        // 5. Check urgency
        if (urgencyLevel.equals("low")) {

            totalScore += 1;

        } else if (urgencyLevel.equals("high")) {

            totalScore -= 1;
        }

        // 6. Determine the final decision
        if (immediateDanger) {

            decisionResult = "Support Organisation Needed";

        } else if (totalScore > 0) {

            decisionResult = "Can Be Solved By Person";

        } else if (totalScore < 0) {

            decisionResult = "Support Organisation Needed";

        } else {

            decisionResult = "Needs Further Assessment";
        }
    }

    // Return the assessment summary
    @Override
    public String getSummary() {

        return "Problem: " + problem
                + "\nPerson Action: " + personAction
                + "\nFrequency: " + problemFrequency
                + "\nImmediate Danger: " + immediateDanger
                + "\nWilling to Communicate: "
                + personWillingToCommunicate
                + "\nUrgency: " + urgencyLevel
                + "\nTotal Score: " + totalScore
                + "\nDecision: " + decisionResult;
    }

    // Getter for the final decision
    public String getDecisionResult() {
        return decisionResult;
    }

    // Getter for the assessment score
    public int getTotalScore() {
        return totalScore;
    }

    // Getter methods for assessment information
    public String getProblem() {
        return problem;
    }

    public String getPersonAction() {
        return personAction;
    }

    public String getProblemFrequency() {
        return problemFrequency;
    }

    public boolean isImmediateDanger() {
        return immediateDanger;
    }

    public boolean isPersonWillingToCommunicate() {
        return personWillingToCommunicate;
    }

    public String getUrgencyLevel() {
        return urgencyLevel;
    }
}
