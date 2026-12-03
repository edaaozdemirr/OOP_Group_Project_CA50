/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stronginstitutions;

/**
 *
 * @author Menomi
 */
public class AuditFeedback {
    private String auditId;
    private String citizenName;
    private String targetInstitution;
    private String issueDescription;
    private String dateSubmitted;

    public AuditFeedback(String auditId, String citizenName, String targetInstitution,
                         String issueDescription, String dateSubmitted) {
        this.auditId = auditId;
        this.citizenName = citizenName;
        this.targetInstitution = targetInstitution;
        this.issueDescription = issueDescription;
        this.dateSubmitted = dateSubmitted;
    }

    public String getAuditId() {
        return auditId;
    }

    public String getCitizenName() {
        return citizenName;
    }

    public String getTargetInstitution() {
        return targetInstitution;
    }

    public String getIssueDescription() {
        return issueDescription;
    }

    public String getDateSubmitted() {
        return dateSubmitted;
    }

    public String toFormattedBlock() {
        return "Audit ID: " + auditId + "\n"
                + "Citizen Name: " + citizenName + "\n"
                + "Target Institution: " + targetInstitution + "\n"
                + "Date Submitted: " + dateSubmitted + "\n"
                + "Issue Description: " + issueDescription + "\n"
                + "--------------------------------------------------\n";
    }

    @Override
    public String toString() {
        return auditId + " - " + citizenName + " (" + targetInstitution + ")";
    }
}
    

