
/**
 * Author: Ty Hobbs
 * Class: ProgramDriver
 * Description:
 * Serves as the main entry point for the HEMS Post-Flight
 * Issue Tracking System. Handles user input, menu navigation,
 * and interactions with the HEMSTracker class.
 *
 * Questions for Peer Review:
 * 1. Is separating the Flight Crew and Admin menus an
 *    effective approach?
 * 2. Are there any suggestions for improving my menu
 *    navigation or user input handling?
 */

package hems;

import java.util.ArrayList;

public class HEMSTracker {

    // Arrays to hold mission and issues
    private ArrayList<FlightMission> missions;
    private ArrayList<PostFlightIssue> issues;

    // Constructor
    public HEMSTracker() {
        missions = new ArrayList<>();
        issues = new ArrayList<>();
    }

    //Get Individual Missions
    public FlightMission getMission(int index) {
        return missions.get(index);
    }//End getMission()

    //Get Individual Issues
    public PostFlightIssue getIssue(int index) {
        return issues.get(index);
    }//End getIssue()

    // Adds a flight mission to the missions ArrayList
    public void addMission(FlightMission mission) {
        missions.add(mission);
    }

    // Adds a post-flight issue to the issues ArrayList
    public void addIssue(PostFlightIssue issue) {
        issues.add(issue);
    }


    // Displays all recorded flight missions
    public void displayAllMissions() {

        if (missions.isEmpty()) {
            System.out.println("No flight missions recorded.");
        } else {
            for (int i = 0; i < missions.size(); i++) {
                System.out.println(missions.get(i).getMissionInfo());
                System.out.println();
            }
        }
    }// end displayAllMissions

    // Displays all recorded post-flight issues
    public void displayAllIssues() {

        if (issues.isEmpty()) {
            System.out.println("No post-flight issues recorded.");
        } else {
            for (int i = 0; i < issues.size(); i++) {
                System.out.println(issues.get(i).getIssueDetails());
                System.out.println();
            }
        }
    }/// end displayAllIssues

    //Find Flight
    public FlightMission findMissionByID(String missionID) {
        for (int i = 0; i < missions.size(); i++) {
            if (missions.get(i).getMissionID().equalsIgnoreCase(missionID)) {
                return missions.get(i);
            }
        }
        return null;
    }//end findMissionByID

    public  void displayOpenIssues(){
        boolean found = false;

        for (int i = 0; i < issues.size(); i++) {

            if (issues.get(i).getStatus().equalsIgnoreCase("Open")) {

                System.out.println(issues.get(i).getIssueDetails());
                System.out.println();

                found = true;
            }
        }

        if (!found) {
            System.out.println("No open post-flight issues found.");
        }

    }//End displayOpenIssues()

    public PostFlightIssue findIssueByID(String issueID) {
        for (int i = 0; i < issues.size(); i++) {
            if (issues.get(i).getIssueID().equalsIgnoreCase(issueID)) {
                return issues.get(i);
            }
        }
        return null;
    }//End findIssueByID

    public int getTotalMissions() {
        return missions.size();
    } //end getMissionTotal

    public int getTotalIssues() {
        return issues.size();
    } //end getTotalIssues

    public int countIssuesByStatus (String status) {
        int count = 0;
        for (int i = 0; i < issues.size(); i++) {
            if (issues.get(i).getStatus().equalsIgnoreCase(status)) {
                count++;
            }
        }
        return count;
    } // end countIssuesByStatus


}
