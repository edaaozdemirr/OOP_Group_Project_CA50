
package justice;

public class HumanRightsCase extends Cases {

    // Additional attribute specific to human rights cases
    private String rightsInvolved;

    // Constructor
    public HumanRightsCase(
            String rightsInvolved,
            int caseId,
            String title,
            String category,
            String description,
            String caseLink) {

        // Call the parent class constructor
        super(caseId, title, category, description, caseLink);

        this.rightsInvolved = rightsInvolved;
    }

    // Getter method
    public String getRightsInvolved() {

        return rightsInvolved;
    }

    // Setter method
    public void setRightsInvolved(String rightsInvolved) {

        this.rightsInvolved = rightsInvolved;
    }

    // Override the parent class displayCase method
    @Override
    public String displayCase() {

        return super.displayCase()
                + "\nRights Involved: " + rightsInvolved;
    }

    // Override the parent class getSummary method
    @Override
    public String getSummary() {

        return super.getSummary()
                + "\nRights Involved: " + rightsInvolved;
    }
}
