
package justice;

public class HumanRightsCase extends Cases {

    // Additional attribute for human rights cases
    private String rightsInvolved;

    // Constructor
    public HumanRightsCase(String rightsInvolved, int caseId,
            String title, String category, String description,
            String caseLink) {

        super(caseId, title, category, description, caseLink);

        this.rightsInvolved = rightsInvolved;
    }

    // Getter
    public String getRightsInvolved() {
        return rightsInvolved;
    }

    // Setter
    public void setRightsInvolved(String rightsInvolved) {
        this.rightsInvolved = rightsInvolved;
    }

    // Override displayCase from the parent class
    @Override
    public String displayCase() {

        return super.displayCase()
                + "\nRights Involved: " + rightsInvolved;
    }

    // Override getSummary from the parent class
    @Override
    public String getSummary() {

        return super.getSummary()
                + "\nRights Involved: " + rightsInvolved;
    }

}
