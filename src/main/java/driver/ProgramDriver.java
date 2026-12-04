/*
 * Author: Ty Hobbs
 * Course: Java I
 * Assignment: Final Project
 * Project: HEMS Post-Flight Issue Tracking System
 * File: ProgramDriver.java
 */

package driver;

import hems.FlightMission;
import hems.PostFlightIssue;
import hems.HEMSTracker;

import java.util.Scanner;

public class ProgramDriver {
    //Scanner for user input
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        // Start Program
        int role = displayMenu();
        System.out.println(role);

        //Validate Bad Input
        while (role < 1 || role > 3) {
            System.out.println("Invalid selection. Please try again.");
            role = displayMenu();
        }
        if(role == 1) {
            System.out.println("You are Flight Crew");
            displayFlightCrewMenu();
        }else if(role == 2) {
            System.out.println("You are Admin");
            //To Do: Create method for Admin Display with PW Protection
            displayAdminMenu();
        } else if (role == 3) {
        System.out.println("Exiting HEMS Tracking System.");
        return;

    } else {
        System.out.println("Invalid selection.");
        role = displayMenu();
    }


        System.out.println("\n\n\nTesting");
        // Create a test flight mission
        FlightMission mission1 = new FlightMission(
                "HEMS-001",
                "11/27/2026",
                "Scene",
                "Air 1",
                "Jane Smith, RN",
                "John Doe, Paramedic",
                "Alex Johnson",
                "Highway Accident Scene",
                "Mercy Medical Center"
        );

        // Display the test mission
        System.out.println(mission1.getMissionInfo());


        // Test post-flight issue
        PostFlightIssue issue1 = new PostFlightIssue(
                "ISS-001",
                "HEMS-001",
                "Equipment",
                "It wouldnt start",
                "High",
                "Open",
                "Maintenance",
                "Awaiting inspection"
        );

        PostFlightIssue issue2 = new PostFlightIssue(
                "ISS-002",
                "HEMS-001",
                "Weather",
                "It was raining.",
                "High",
                "Open",
                "Weather",
                "Awaiting management review"
        );

        // Display the test issue
        System.out.println();
        System.out.println(issue1.getIssueDetails());


        // Create the HEMS tracker
        HEMSTracker tracker = new HEMSTracker();

        // Add the mission and issue to the tracker
        tracker.addMission(mission1);
        tracker.addIssue(issue1);

        // Testing Display all recorded missions
        System.out.println("Testing All Flight Missions");
        tracker.displayAllMissions();

        // Testing Display all recorded issues
        System.out.println("Testing All Issues");
        tracker.displayAllIssues();

    }//End Mainm

    public static int displayMenu() {
        System.out.println("========== HEMS TRACKING SYSTEM ==========");
        System.out.println("Please choose one of the following options:");
        System.out.println("1. Flight Crew");
        System.out.println("2. Admin");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
        Scanner input = new Scanner(System.in);
        int choice;
        choice = input.nextInt();
        return choice;
    }//End displayMenu()

    public static void displayFlightCrewMenu(){
        System.out.println("Flight Crew Menu");
        System.out.println("FLIGHT CREW MENU");
        System.out.println("Please choose one of the following options:");
        System.out.println("1. Flight Crew Opt 1");
        System.out.println("2. Flight Crew Opt 2");
        System.out.println("3. Flight Crew Opt 3");
        System.out.println("4. Flight Crew Opt 4");
        System.out.println("5. Return to Main Menu");
        System.out.println("======================================");
        System.out.print("Enter your choice: ");

        int choice = input.nextInt();

        // Validate user selection
        while (choice < 1 || choice > 5) {
            System.out.println("Invalid selection. Please try again.");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
        }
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

            System.out.println("ADMIN MENU ");
            System.out.println("Please choose one of the following options:");
            System.out.println("1.Admin Opt 1");
            System.out.println("2. Admin Opt 2");
            System.out.println("3.Admin Opt 1");
            System.out.println("4. Admin Opt 4");
            System.out.println("5. Admin Opt 5");
            System.out.println("6. Admin Opt 6");
            System.out.println("7. Return to Main Menu");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();

            // Validate user selection
            while (choice < 1 || choice > 7) {
                System.out.println("Invalid selection. Please try again.");
                System.out.print("Enter your choice: ");
                choice = input.nextInt();
            }

            // To Do: Do selection methods

        } else {
            System.out.println("Invalid username or password.");
            System.out.println("Access denied.");
        }
    }//End displayAdminMenu()

}
