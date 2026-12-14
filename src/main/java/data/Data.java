package data;
import hems.FlightMission;
import hems.HEMSTracker;
import hems.PostFlightIssue;


public class Data {

    //Test Data so I don't have to keep entering it for testing
    public static void testData(HEMSTracker tracker){
        //HEMSTracker tracker = new HEMSTracker();
        //Test Mission 1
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
        tracker.addMission(mission1);

        //Test Mission 1
        FlightMission mission2 = new FlightMission(
                "HEMS-002",
                "12/01/2026",
                "Interfacility",
                "Air 2",
                "Nurse Ratchet, RN",
                "Johnny Roy, Paramedic",
                "Alex Johnson",
                "Ottumwa Hospital",
                "Univeristy of Iowa"
        );
        tracker.addMission(mission2);

        //Test Issue 1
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
        tracker.addIssue(issue1);

        //Test Issue 2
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
        tracker.addIssue(issue2);
        System.out.println("Test Data Added");
    }//end testData



}

