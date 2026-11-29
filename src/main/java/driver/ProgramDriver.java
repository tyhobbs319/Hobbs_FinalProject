package driver;

import hems.FlightMission;
import hems.PostFlightIssue;

public class ProgramDriver {
    public static void main(String[] args) {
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

        // Display the test issue
        System.out.println();
        System.out.println(issue1.getIssueDetails());


    }//End Mainm
}
