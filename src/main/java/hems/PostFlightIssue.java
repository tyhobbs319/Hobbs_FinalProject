/**
 * Author: Ty Hobbs
 * Class: PostFlightIssue
 * Description:
 * Represents an issue reported after a completed
 * HEMS flight mission. Stores
 * issue details including the issue ID, associated mission ID,
 * category, description, priority, status, assigned person,
 * and follow-up notes.
 */

package hems;

public class PostFlightIssue {

    // Instance variables
    private String issueID;
    private String missionID;
    private String category;
    private String description;
    private String priority;
    private String status;
    private String assignedTo;
    private String followUpNotes;


    // Constructor
    public PostFlightIssue(String issueID, String missionID,
                           String category, String description,
                           String priority, String status,
                           String assignedTo, String followUpNotes) {

        this.issueID = issueID;
        this.missionID = missionID;
        this.category = category;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.assignedTo = assignedTo;
        this.followUpNotes = followUpNotes;
    }

    //Getters


    public String getIssueID() {
        return issueID;
    }

    public String getMissionID() {
        return missionID;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public String getFollowUpNotes() {
        return followUpNotes;
    }

    //Setters

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }

    public void setFollowUpNotes(String followUpNotes) {
        this.followUpNotes = followUpNotes;
    }

    //Display

    // Returns formatted post-flight issue information
    public String getIssueDetails() {
        return "╔════════════════════════════════════════╗\n" +
                "          🛠️ POST-FLIGHT ISSUE RECORD\n" +
                "╚════════════════════════════════════════╝\n" +
                "🆔 Issue ID: " + issueID + "\n" +
                "🔢 Mission ID: " + missionID + "\n" +
                "🏷️ Category: " + category + "\n" +
                "📝 Description: " + description + "\n" +
                "🚦 Priority: " + priority + "\n" +
                "📌 Status: " + status + "\n" +
                "👤 Assigned To: " + assignedTo + "\n" +
                "📓 Follow-Up Notes: " + followUpNotes + "\n" +
                "══════════════════════════════════════════";
    }


}
