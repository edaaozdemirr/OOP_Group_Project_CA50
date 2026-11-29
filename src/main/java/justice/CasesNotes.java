
package justice;

public class CasesNotes {

    // Private attributes
    private int noteId;
    private String noteText;
    private int caseId;

    // Constructor
    public CasesNotes(int noteId, String noteText, int caseId) {

        this.noteId = noteId;
        this.noteText = noteText;
        this.caseId = caseId;
    }

    // Getter methods
    public int getNoteId() {
        return noteId;
    }

    public String getNoteText() {
        return noteText;
    }

    public int getCaseId() {
        return caseId;
    }

    // Setter methods
    public void setNoteId(int noteId) {
        this.noteId = noteId;
    }

    public void setNoteText(String noteText) {
        if (noteText != null && !noteText.trim().isEmpty()) {
            this.noteText = noteText;
        }
    }

    public void setCaseId(int caseId) {
        this.caseId = caseId;
    }

    // Display note information
    public String displayNote() {

        return "Note ID: " + noteId
                + "\nCase ID: " + caseId
                + "\nNote: " + noteText;
    }

    // Edit an existing note
    public void editNote(String newText) {

        if (newText != null && !newText.trim().isEmpty()) {
            this.noteText = newText;
        }
    }
}
