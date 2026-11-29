
package justice;

public class Cases implements Summarizable {

    // Private attributes
    private int caseId;
    private String title;
    private String category;
    private String description;
    private String caseLink;

    // Constructor
    public Cases(int caseId, String title, String category,
                 String description, String caseLink) {

        this.caseId = caseId;
        this.title = title;
        this.category = category;
        this.description = description;
        this.caseLink = caseLink;
    }

    // Getter methods
    public int getCaseId() {
        return caseId;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getCaseLink() {
        return caseLink;
    }

    // Setter methods
    public void setCaseId(int caseId) {
        this.caseId = caseId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCaseLink(String caseLink) {
        this.caseLink = caseLink;
    }

    // Display case information
    public String displayCase() {

        return "Case ID: " + caseId
                + "\nCase Title: " + title
                + "\nCase Category: " + category
                + "\nCase Description: " + description
                + "\nCase Link: " + caseLink;
    }

    // Return a summary using the Summarizable interface
    @Override
    public String getSummary() {

        return "Summary:"
                + "\nCase Title: " + title
                + "\nCase Category: " + category
                + "\nCase Description: " + description;
    }
}
