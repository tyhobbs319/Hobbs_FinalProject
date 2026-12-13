package data;

import hems.FlightMission;
import hems.PostFlightIssue;
import hems.HEMSTracker;

import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileManager {

    public static void saveMissions(HEMSTracker tracker) {
        try {
            PrintWriter writer = new PrintWriter("missions.txt");

            for (int i = 0; i < tracker.getTotalMissions(); i++) {
                FlightMission mission = tracker.getMission(i);

                writer.println(mission.getMissionID());
                writer.println(mission.getDate());
                writer.println(mission.getMissionType());
                writer.println(mission.getAircraft());
                writer.println(mission.getCrew1());
                writer.println(mission.getCrew2());
                writer.println(mission.getPilot());
                writer.println(mission.getOrigin());
                writer.println(mission.getDestination());
            }

            writer.close();

            if (writer.checkError()) {
                System.out.println("Error saving flight missions.");
            } else {
                System.out.println("Flight missions saved successfully.");
            }

        } catch (IOException e) {
            System.out.println("Error saving flight missions.");
        }

    }//End saveMissions()

    public static void saveIssues(HEMSTracker tracker) {
        try {
            PrintWriter writer = new PrintWriter("issues.txt");
            for (int i = 0; i < tracker.getTotalIssues(); i++) {
            PostFlightIssue issue = tracker.getIssue(i);

                writer.println(issue.getIssueID());
                writer.println(issue.getMissionID());
                writer.println(issue.getCategory());
                writer.println(issue.getDescription());
                writer.println(issue.getPriority());
                writer.println(issue.getStatus());
                writer.println(issue.getAssignedTo());
                writer.println(issue.getFollowUpNotes());
            }
            writer.close();
            if (writer.checkError()) {
                System.out.println("Error saving issues.");
            }else {
                System.out.println("Issues saved successfully.");
            }
        }catch (IOException e) {
            System.out.println("Error saving issues.");
        }
    }//end saveIssues


}//End FileManager class