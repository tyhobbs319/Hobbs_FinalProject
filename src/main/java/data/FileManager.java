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
            } else {
                System.out.println("Issues saved successfully.");
            }
        } catch (IOException e) {
            System.out.println("Error saving issues.");
        }
    }//end saveIssues

    public static void loadMissions(HEMSTracker tracker) {
        File file = new File("missions.txt");

        if (!file.exists()) {
            System.out.println("Error, cannot find file.");
            return;
        }
        try {
            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String missionID = reader.nextLine();
                String date = reader.nextLine();
                String missionType = reader.nextLine();
                String aircraft = reader.nextLine();
                String crew1 = reader.nextLine();
                String crew2 = reader.nextLine();
                String pilot = reader.nextLine();
                String origin = reader.nextLine();
                String destination = reader.nextLine();

                FlightMission mission = new FlightMission(
                        missionID,
                        date,
                        missionType,
                        aircraft,
                        crew1,
                        crew2,
                        pilot,
                        origin,
                        destination
                );
                tracker.addMission(mission);
            }
            reader.close();
            System.out.println("Flight missions loaded successfully.");
        } catch (IOException e) {
            System.out.println("Error loading file.");
        }
    } // end loadMissions()

    public static void loadIssues(HEMSTracker tracker) {
        File file = new File("issues.txt");
        if (!file.exists()) {
            System.out.println("Error, cannot find file.");
            return;
        }
        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String issueID = reader.nextLine();
                String missionID = reader.nextLine();
                String category = reader.nextLine();
                String description = reader.nextLine();
                String priority = reader.nextLine();
                String status = reader.nextLine();
                String assignedTo = reader.nextLine();
                String followUpNotes = reader.nextLine();

                PostFlightIssue issue = new PostFlightIssue(
                        issueID,
                        missionID,
                        category,
                        description,
                        priority,
                        status,
                        assignedTo,
                        followUpNotes
                );
                tracker.addIssue(issue);
            }
            reader.close();
            System.out.println("Flight issues loaded successfully.");
        } catch (IOException e) {
            System.out.println("Error loading file.");
        }
    }// End loadIssues
}//End FileManager class