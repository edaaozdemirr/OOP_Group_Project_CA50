
package justice;

public class ActionSuggestion implements Summarizable {

    // Form identification
    private int formNumber;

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

    // Default constructor
    public ActionSuggestion() {
        formNumber = 0;
        problem = "";
        personAction = "";
        problemFrequency = "";
        immediateDanger = false;
        personWillingToCommunicate = false;
        urgencyLevel = "";
        totalScore = 0;
        decisionResult = "";
    }

    // Constructor used when loading a saved assessment
    public ActionSuggestion(int formNumber, String problem,
            String personAction, String problemFrequency,
            boolean immediateDanger, boolean personWillingToCommunicate,
            String urgencyLevel, int totalScore, String decisionResult) {

        this.formNumber = formNumber;
        this.problem = problem;
        this.personAction = personAction;
        this.problemFrequency = problemFrequency;
        this.immediateDanger = immediateDanger;
        this.personWillingToCommunicate = personWillingToCommunicate;
        this.urgencyLevel = urgencyLevel;
        this.totalScore = totalScore;
        this.decisionResult = decisionResult;
    }

    // Set the form number
    public void setFormNumber(int formNumber) {
        this.formNumber = formNumber;
    }

    // Store answers received from ActionGUI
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

        if (this.problem.equals("harrasment")) {
            this.problem = "harassment";
        }
    }

    // Calculate the assessment score
    public void calculateAssessment() {

        totalScore = 0;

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

        if (personAction.equals("physical")) {
            totalScore -= 1;
        } else if (personAction.equals("none")) {
            totalScore += 1;
        }

        if (problemFrequency.equals("one_time")) {
            totalScore += 1;
        } else if (problemFrequency.equals("ongoing")
                || problemFrequency.equals("repeated")) {
            totalScore -= 1;
        }

        if (personWillingToCommunicate) {
            totalScore += 1;
        } else {
            totalScore -= 1;
        }

        if (urgencyLevel.equals("low")) {
            totalScore += 1;
        } else if (urgencyLevel.equals("high")) {
            totalScore -= 1;
        }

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

    // Return a readable assessment summary
    @Override
    public String getSummary() {

        return "Problem: " + problem.replace("_", " ")
                + "\nPerson Action: " + personAction
                + "\nFrequency: " + problemFrequency.replace("_", " ")
                + "\nImmediate Danger: " + (immediateDanger ? "Yes" : "No")
                + "\nWilling to Communicate: "
                + (personWillingToCommunicate ? "Yes" : "No")
                + "\nUrgency: " + urgencyLevel
                + "\nTotal Score: " + totalScore
                + "\nDecision: " + decisionResult;
    }

    // Convert an assessment into one line for the text file
    public String toFileRecord() {

        return formNumber + "|"
                + problem + "|"
                + personAction + "|"
                + problemFrequency + "|"
                + immediateDanger + "|"
                + personWillingToCommunicate + "|"
                + urgencyLevel + "|"
                + totalScore + "|"
                + decisionResult;
    }

    // Reconstruct an assessment from one line in the text file
    public static ActionSuggestion fromFileRecord(String line) {

        String[] parts = line.split("\\|", -1);

        if (parts.length != 9) {
            throw new IllegalArgumentException("Invalid assessment record.");
        }

        return new ActionSuggestion(
                Integer.parseInt(parts[0]),
                parts[1],
                parts[2],
                parts[3],
                Boolean.parseBoolean(parts[4]),
                Boolean.parseBoolean(parts[5]),
                parts[6],
                Integer.parseInt(parts[7]),
                parts[8]
        );
    }

    // Getter methods
    public int getFormNumber() {
        return formNumber;
    }

    public String getDecisionResult() {
        return decisionResult;
    }

    public int getTotalScore() {
        return totalScore;
    }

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
