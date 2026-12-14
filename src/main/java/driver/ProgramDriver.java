/*
 * Ty Hobbs - tjhobbs1
 * CIS171 Online
 * Date: 12/13/2026
 * Operating System: macOS
 * IDE: IntelliJ IDEA
 * Program Description(short):
 * HEMS Post-Flight Issue Tracking System designed to record
 * completed flight missions, report and manage operational
 * issues, display summary statistics, and save and retrieve
 * mission and issue records using text files.
 *
 * Academic Honesty: I attest that this is my original work.
 * I have not used unauthorized source code, either modified
 * or unmodified.
 *
 * Documentation of Resources Used:
 * - CIS171 course materials, lectures, and coding examples
 * - Stack Overflow
 * - Claude for assistance with JUNIT Creation
 */

package driver;

import data.FileManager;
import hems.FlightMission;
import hems.PostFlightIssue;
import hems.HEMSTracker;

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

        // Start Program
        int role;

        do {
            role = displayMenu();

            while (role < 1 || role > 3) {
                System.out.println("❌ That isn't an option. Please enter 1, 2, or 3");
                role = displayMenu();
            }
            if (role == 1) {
                System.out.println("\uD83D\uDE81 Logged in as: Flight Crew");
                displayFlightCrewMenu();
            } else if (role == 2) {
                System.out.println("\uD83D\uDEE0\uFE0F Logged in as: Admin");
                displayAdminMenu();
            }
        } while (role != 3);
        //This wil save the mission and issue to the .txt file
        FileManager.saveMissions(tracker);
        FileManager.saveIssues(tracker);
        displayExitMenu();
        input.close();
    }

    private static void displayExitMenu() {
        System.out.println("\uD83D\uDC4B Thanks for using the HEMS Tracker. Stay safe out there!");
    }

    public static int displayMenu() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║      🚁  HEMS FLIGHT ISSUE TRACKER      ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("Who is using the system today?");
        System.out.println();
        System.out.println("  1️⃣  👩‍✈️ Flight Crew");
        System.out.println("  2️⃣  🛠️ Admin");
        System.out.println("  3️⃣  🚪 Exit");
        System.out.println();
        System.out.print("👉 Enter your choice (1-3): ");
        //Scanner input = new Scanner(System.in);
        int choice;
        choice = input.nextInt();
        return choice;
    }//End displayMenu()

    public static void displayFlightCrewMenu() {
        int choice;
        do {
            System.out.println();
            System.out.println("╔════════════════════════════════════════╗");
            System.out.println("║        🚁  FLIGHT CREW MENU  🚁         ║");
            System.out.println("╚════════════════════════════════════════╝");
            System.out.println("What would you like to do?");
            System.out.println();
            System.out.println("  📝 1. Record Completed Flight Mission");
            System.out.println("  🛠️ 2. Report Post-Flight Issue");
            System.out.println("  🔍 3. Search Flight Missions");
            System.out.println("  📋 4. View Post-Flight Issues");
            System.out.println("  ↩️ 5. Return to Main Menu");
            System.out.println();
            System.out.print("👉 Enter your choice (1-5): ");

            choice = input.nextInt();

            // Validate user selection
            while (choice < 1 || choice > 5) {
                System.out.println("❌ That isn't an option. Please enter a number from 1 to 5.");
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
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║          🔐  ADMIN LOGIN  🔐            ║");
        System.out.println("╚════════════════════════════════════════╝");

        System.out.print("\uD83D\uDC64 Enter username: ");
        String userName = input.next();

        System.out.print("\uD83D\uDD11 Enter password: ");
        String password = input.next();

        //I know this poor practice but limited due to no database.
        if (userName.equals("admin") && password.equals("admin")) {
            System.out.println("✅ Login successful. Welcome, Admin!");
            int choice;
            do {
                System.out.println();
                System.out.println("╔════════════════════════════════════════╗");
                System.out.println("║          🛠️  ADMIN MENU  🛠️            ║");
                System.out.println("╚════════════════════════════════════════╝");
                System.out.println("What would you like to do?");
                System.out.println();
                System.out.println("  ✈️ 1. Display All Flight Missions");
                System.out.println("  🔍 2. Search Flight Missions");
                System.out.println("  📋 3. Display All Post-Flight Issues");
                System.out.println("  ⚠️ 4. Display Open Issues");
                System.out.println("  🔧 5. Manage Post-Flight Issue");
                System.out.println("  📊 6. Display Operational Summary");
                System.out.println("  ↩️ 7. Return to Main Menu");
                System.out.println();
                System.out.print("👉 Enter your choice (1-7): ");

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
                } else if (choice == 2) {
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
                } else if (choice == 4) {
                    //4 Display Open Issues
                    tracker.displayOpenIssues();
                    input.nextLine();
                    System.out.println("Press Enter to continue...");
                    input.nextLine();
                } else if (choice == 5) {
                    //5 Manage Post Flight
                    managePostFlightIssue();
                    System.out.println("Press Enter to continue...");
                    input.nextLine();
                } else if (choice == 6) {
                    displaySummary();
                    input.nextLine();
                    System.out.println("Press Enter to continue...");
                    input.nextLine();
                }
            } while (choice != 7);
        } else {
            System.out.println("❌ Invalid username or password.");
            System.out.println("\uD83D\uDEAB Access denied. Returning to the main menu.");
        }
    }//End displayAdminMenu()

    public static void recordFlightMission() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     📝  RECORD COMPLETED MISSION  📝    ║");
        System.out.println("╚════════════════════════════════════════╝");

        input.nextLine();

        System.out.print("\uD83D\uDD22 Flight Number: ");
        String missionID = input.nextLine();

        System.out.print("\uD83D\uDCC5 Mission Date (MM/DD/YYYY): ");
        String date = input.nextLine();

        System.out.print("\uD83D\uDE91 Mission Type (Scene or Transfer): ");
        String missionType = input.nextLine();

        System.out.print("\uD83D\uDE81 Aircraft: ");
        String aircraft = input.nextLine();

        System.out.print("\uD83E\uDDD1\u200D⚕\uFE0F First Crew Member: ");
        String crew1 = input.nextLine();

        System.out.print("\uD83E\uDDD1\u200D⚕\uFE0F Second Crew Member: ");
        String crew2 = input.nextLine();

        System.out.print("\uD83D\uDC68\u200D✈\uFE0F Pilot: ");
        String pilot = input.nextLine();

        System.out.print("\uD83D\uDCCD Origin: ");
        String origin = input.nextLine();

        System.out.print("\uD83C\uDFE5 Destination: ");
        String destination = input.nextLine();

        // Create the flight mission
        FlightMission mission = new FlightMission(missionID, date, missionType, aircraft, crew1, crew2, pilot, origin, destination);

        tracker.addMission(mission);

        //Add Mission to .txt file
        FileManager.saveMissions(tracker);

        System.out.println("✅ Flight Mission recorded and saved successfully.");

    }//End recordFlightMission

    public static void reportPostFlightIssue() {
        System.out.println("Enter Flight Issue");


        input.nextLine();

        System.out.print("\uD83C\uDD94 Issue ID: ");
        String issueID = input.nextLine();

        //Prevent Duplicate Entry
        while (issueID.trim().isEmpty() || tracker.findIssueByID(issueID) != null) {
            System.out.println("Issue ID cannot be blank or already exist.");
            System.out.print("\uD83D\uDD01 Enter a different Issue ID: ");
            issueID = input.nextLine();
        }

        System.out.print("\uD83D\uDD22 Associated Flight Number: ");
        String missionID = input.nextLine();
        //Only can associate with a actual flight number
        while (missionID.trim().isEmpty() || tracker.findMissionByID(missionID) != null) {
            System.out.println("Flight Number cannot be blank or already exist.");
            System.out.print("\uD83D\uDD01 Enter a valid Flight Number: ");
            missionID = input.nextLine();
        }

        System.out.print("\uD83C\uDFF7\uFE0F Issue Category: ");
        String category = input.nextLine();

        System.out.print("\uD83D\uDCDD Issue Description: ");
        String description = input.nextLine();

        System.out.print("\uD83D\uDEA6 Priority: ");
        String priority = input.nextLine();

        //Defaulted for New Issue Can be updated by Admin
        String status = "Open";
        String assignedTo = "None One";
        String followUpNotes = "";

        //Create a new Post Flight Option
        PostFlightIssue issue = new PostFlightIssue(issueID, missionID, category, description, priority, status, assignedTo, followUpNotes);

        tracker.addIssue(issue);
        //added to .txt file
        FileManager.saveIssues(tracker);

        System.out.println("✅ Post-flight issue reported and saved successfully.");

    }//End reportPostFlightIssue

    public static void searchFlightMission() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     🔍  SEARCH FLIGHT MISSIONS  🔍      ║");
        System.out.println("╚════════════════════════════════════════╝");

        input.nextLine();
        System.out.println();

        System.out.print("🔢 Enter Flight Number: ");
        String missionID = input.nextLine();

        //Search
        FlightMission mission = tracker.findMissionByID(missionID);


        if (mission != null) {
            System.out.println("Flight Mission record successful.");
            System.out.println(mission.getMissionInfo());
        } else {
            System.out.println("Record not found.");
        }
    }//end searchFlightMission

    public static void managePostFlightIssue() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    🔧  MANAGE POST-FLIGHT ISSUE  🔧     ║");
        System.out.println("╚════════════════════════════════════════╝");
        input.nextLine();

        System.out.print("🆔 Enter Issue ID: ");
        String issueID = input.nextLine();

        PostFlightIssue issue = tracker.findIssueByID(issueID);

        //Issue Menu
        if (issue != null) {
            System.out.println("✅ Issue found:");
            System.out.println(issue.getIssueDetails());
            System.out.println("Select the new status:");
            System.out.println("  🔴 1. Open");
            System.out.println("  🟡 2. In Progress");
            System.out.println("  🟢 3. Resolved");
            System.out.print("👉 Enter your choice (1-3): ");;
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
            } else if (statusChoice == 2) {
                issue.setStatus("In Progress");
            } else if (statusChoice == 3) {
                issue.setStatus("Resolved");
            }
            input.nextLine();
            System.out.println("Status for " + issueID + " Updated to " + issue.getStatus() + " Successfully!");

            //Note Update for issue
            System.out.println("Notes for " + issueID);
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

    public static void displaySummary() {
        System.out.println();
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     📊  OPERATIONAL SUMMARY  📊         ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println("✈️ Total Flight Missions: " + tracker.getTotalMissions());
        System.out.println("📋 Total Post-Flight Issues: " + tracker.getTotalIssues());

        System.out.println();
        System.out.println("🔎 ISSUES BY STATUS");
        System.out.println("  🔴 Open: " + tracker.countIssuesByStatus("Open"));
        System.out.println("  🟡 In Progress: " + tracker.countIssuesByStatus("In Progress"));
        System.out.println("  🟢 Resolved: " + tracker.countIssuesByStatus("Resolved"));
    }// end displaySummary


}
