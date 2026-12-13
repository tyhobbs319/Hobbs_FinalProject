/*
 * Author: Ty Hobbs
 * Course: Java I
 * Assignment: Final Project
 * Project: HEMS Post-Flight Issue Tracking System
 * File: ProgramDriver.java
 */

package driver;

import data.FileManager;
import hems.FlightMission;
import hems.PostFlightIssue;
import hems.HEMSTracker;
import data.Data;

import java.util.Scanner;

public class ProgramDriver {
    //Scanner for user input
    private static Scanner input = new Scanner(System.in);

    private static HEMSTracker tracker = new HEMSTracker();

    public static void main(String[] args) {
        //Load Saved Data
        FileManager.loadMissions(tracker);
        FileManager.loadIssues(tracker);
        //Load Test Data
        //Data.testData(tracker);
        // Start Program
        int role;
        //System.out.println(role);
    do {
        role = displayMenu();

        while (role < 1 || role > 3) {
            System.out.println("Invalid selection. Please try again.");
            role = displayMenu();
        }
        if (role == 1) {
            System.out.println("You are Flight Crew");
            displayFlightCrewMenu();
        } else if (role == 2) {
            System.out.println("You are Admin");
            displayAdminMenu();
        }
    }while (role != 3);
        //This wil save the mission and issue to the .txt file
        FileManager.saveMissions(tracker);
        FileManager.saveIssues(tracker);
        displayExitMenu();
        input.close();
    }




        //System.out.println("\n\n\nTesting");
        // Create a test flight mission


        // Display the test mission
        //System.out.println(mission1.getMissionInfo());


        // Test post-flight issue


        // Display the test issue
//        System.out.println();
//        System.out.println(issue1.getIssueDetails());


        // Create the HEMS tracker


        // Add the mission and issue to the tracker
        //tracker.addMission(mission1);
        //tracker.addIssue(issue1);

        // Testing Display all recorded missions
        //System.out.println("Testing All Flight Missions");
        //tracker.displayAllMissions();

        // Testing Display all recorded issues
        //System.out.println("Testing All Issues");
        //tracker.displayAllIssues();

    //End Mainm

    private static void displayExitMenu() {
        System.out.println("Thank you for using Flight Tracker");
    }

    public static int displayMenu() {
        System.out.println("========== HEMS TRACKING SYSTEM ==========");
        System.out.println("Please choose one of the following options:");
        System.out.println("1. Flight Crew");
        System.out.println("2. Admin");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
        //Scanner input = new Scanner(System.in);
        int choice;
        choice = input.nextInt();
        return choice;
    }//End displayMenu()

    public static void displayFlightCrewMenu(){
        int choice;
        do {
            System.out.println("FLIGHT CREW MENU");
            System.out.println("Please choose one of the following options:");
            System.out.println("1. Record Completed Flight Mission");
            System.out.println("2. Report Post-Flight Issue");
            System.out.println("3. Search Flight Missions");
            System.out.println("4. View Post-Flight Issues");
            System.out.println("5. Return to Main Menu");
            System.out.println("======================================");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            // Validate user selection
            while (choice < 1 || choice > 5) {
                System.out.println("Invalid selection. Please try again.");
                System.out.print("Enter your choice: ");
                choice = input.nextInt();
            }

            //1 = Record Flight Mission
            if (choice == 1) {
                recordFlightMission();
                System.out.println("Press Enter to Continue To Return to the Menu");
                input.nextLine();
            } else if (choice == 2) {
                //2 = Report Post-Flight Issue
                reportPostFlightIssue();
                System.out.println("Press Enter to Continue To Return to the Menu");
                input.nextLine();
            } else if (choice == 3) {
                //3 = Search Flight
                searchFlightMission();
                System.out.println("Press Enter to Continue To Return to the Menu");
                input.nextLine();

            } else if (choice == 4) {
                //4 View Post Flight Issues
                tracker.displayAllIssues();
                input.nextLine();

                System.out.println("Press Enter to Continue To Return to the Menu");
                input.nextLine();

            }
        } while (choice != 5);
    }//End displayFlightCrewMenu()

    public static void displayAdminMenu() {
        System.out.println("========== ADMIN LOGIN ==========");

        System.out.print("Enter username: ");
        String userName = input.next();

        System.out.print("Enter password: ");
        String password = input.next();

        //I know this poor practice but limited due to no database.
        if (userName.equals("admin") && password.equals("admin")) {
            System.out.println("Login successful.");
        int choice;
        do {
            System.out.println("ADMIN MENU ");
            System.out.println("Please choose one of the following options:");
            System.out.println("1. Display All Flight Missions");
            System.out.println("2. Search Flight Missions");
            System.out.println("3. Display All Post-Flight Issues");
            System.out.println("4. Display Open Issues");
            System.out.println("5. Manage Post-Flight Issue");
            System.out.println("6. Display Operational Summary");
            System.out.println("7. Return to Main Menu");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            // Validate user selection
            while (choice < 1 || choice > 7) {
                System.out.println("Invalid selection. Please try again.");
                System.out.print("Enter your choice: ");
                choice = input.nextInt();
            }

            //1 Display All Flighs
            if (choice == 1) {
                tracker.displayAllMissions();

                input.nextLine();
                System.out.println("Press Enter to Continue");
                input.nextLine();
            }else if (choice == 2) {
                //2 = Search Flight Missions
                searchFlightMission();
                System.out.println("Press Enter to Continue");
                input.nextLine();
            } else if (choice == 3) {
                //3 = Display Flight Issues2
                tracker.displayAllIssues();
                input.nextLine();
                System.out.print("Press Enter to continue...");
                input.nextLine();
            }
            else if (choice == 4) {
                //4 Display Open Issues
                tracker.displayOpenIssues();
                input.nextLine();
                System.out.println("Press Enter to continue...");
                input.nextLine();
            }
            else if (choice == 5) {
                //5 Manage Post Flight
                managePostFlightIssue();
                System.out.println("Press Enter to continue...");
                input.nextLine();
            }
            else if (choice == 6) {
                displaySummary();
                input.nextLine();
                System.out.println("Press Enter to continue...");
                input.nextLine();
            }
        }while (choice != 7);
        } else {
            System.out.println("Invalid username or password.");
            System.out.println("Access denied.");
        }
    }//End displayAdminMenu()

    public static void recordFlightMission(){
        System.out.println("Enter Flight Info");

        input.nextLine();

        System.out.print("Flight Number: ");
        String missionID = input.nextLine();

        System.out.print("Enter Mission Date (MM/DD/YYYY): ");
        String date = input.nextLine();

        System.out.print("Enter Mission Type (Scene or Transfer): ");
        String missionType = input.nextLine();

        System.out.print("Enter Aircraft: ");
        String aircraft = input.nextLine();

        System.out.print("Enter First Crew Member: ");
        String crew1 = input.nextLine();

        System.out.print("Enter Second Crew Member: ");
        String crew2 = input.nextLine();

        System.out.print("Enter Pilot: ");
        String pilot = input.nextLine();

        System.out.print("Enter Mission Origin: ");
        String origin = input.nextLine();

        System.out.print("Enter Mission Destination: ");
        String destination = input.nextLine();

        // Create the flight mission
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

        //Add Mission to .txt file
        FileManager.saveMissions(tracker);

        System.out.println("Flight Mission record successful.");

    }//End recordFlightMission

    public static void reportPostFlightIssue(){
        System.out.println("Enter Flight Issue");


        input.nextLine();

        System.out.print("Enter Issue ID: ");
        String issueID = input.nextLine();

        //Prevent Duplicate Entry
        while (issueID.trim().isEmpty() ||
                tracker.findIssueByID(issueID) != null) {
            System.out.println("Issue ID cannot be blank or already exist.");
            System.out.print("Enter a different Issue ID: ");
            issueID = input.nextLine();
        }

        System.out.print("Enter Associated Flight Number: ");
        String missionID = input.nextLine();
        //Only can associate with a actual flight number
        while (missionID.trim().isEmpty() ||
                tracker.findMissionByID(missionID) != null) {
            System.out.println("Flight Number cannot be blank or already exist.");
            System.out.print("Enter a valid Flight Number: ");
            missionID = input.nextLine();
        }

        System.out.print("Enter Issue Category: ");
        String category = input.nextLine();

        System.out.print("Enter Issue Description: ");
        String description = input.nextLine();

        System.out.print("Enter Priority: ");
        String priority = input.nextLine();

        //Defaulted for New Issue Can be updated by Admin
        String  status = "Open";
        String  assignedTo = "None One";
        String followUpNotes = "";

        //Create a new Post Flight Option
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
        //added to .txt file
        FileManager.saveIssues(tracker);

        System.out.println("Post-flight issue successful");

    }//End reportPostFlightIssue

    public static void searchFlightMission(){
        System.out.println("Search Flight Mission");

        input.nextLine();
        System.out.print("Enter Flight Number: ");
        String missionID = input.nextLine();

        //Search
        FlightMission mission = tracker.findMissionByID(missionID);

        if (mission != null) {
            System.out.println("Flight Mission record successful.");
            System.out.println(mission.getMissionInfo());
        }else{
            System.out.println("Record not found.");
        }
    }//end searchFlightMission

    public static void managePostFlightIssue() {
        System.out.println("Manage Post-Flight Issue");
        input.nextLine();

        System.out.print("Enter Issue ID: ");
        String issueID = input.nextLine();

        PostFlightIssue issue = tracker.findIssueByID(issueID);

        //Issue Menu
        if (issue != null) {
            System.out.println("Issue found.");
            System.out.println(issue.getIssueDetails());
            System.out.println("Status Update Menu");
            System.out.println("Select New Issue Status:");
            System.out.println("1. Open");
            System.out.println("2. In Progress");
            System.out.println("3. Resolved");
            System.out.print("Enter your choice: ");
            int statusChoice = input.nextInt();

        //Update Satus
        while (statusChoice < 1 || statusChoice > 3) {
            System.out.println("Invalid selection. Please try again.");
            System.out.print("Enter your choice: ");
            statusChoice = input.nextInt();
        }
            //Set the new status
            if (statusChoice == 1) {
                issue.setStatus("Open");
            }else if (statusChoice == 2) {
                issue.setStatus("In Progress");
            }else if (statusChoice == 3) {
                issue.setStatus("Resolved");
            }
            input.nextLine();
            System.out.println("Status for " + issueID + " Updated to "
                    + issue.getStatus() + " Successfully!");

            //Note Update for issue
            System.out.println("Notes for " +  issueID);
            System.out.println("Current Follow-Up Notes: " + issue.getFollowUpNotes());
            System.out.println("Enter Note: ");
            String followUpNotes = input.nextLine();

            //Update Note
            issue.setFollowUpNotes(followUpNotes);

            System.out.println("Follow-Up Notes for " + issueID + " Updated Successfully!");
            //Save to .txt file
            FileManager.saveIssues(tracker);

        } else {
            System.out.println("Issue not found.");
        }
    }//End managePostFlightIssue

    public static void displaySummary(){
        System.out.println("Stats");
        System.out.println("Total Flight Missions: " + tracker.getTotalMissions());
        System.out.println("Total Post-Flight Issues: " + tracker.getTotalIssues());

        System.out.println(" ");
        System.out.println("Count by Issues");
        System.out.println("Open Issues: " + tracker.countIssuesByStatus("Open"));
        System.out.println("In Progress: " + tracker.countIssuesByStatus("In Progress"));
        System.out.println("Resolved Issues: " + tracker.countIssuesByStatus("Resolved"));
    }// end displaySummary



}
