package hems;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HEMSTrackerTest {
    private HEMSTracker tracker;

    @BeforeEach
    void setUp() {
        tracker = new HEMSTracker();
    }

    @Test
    void testEmptyTracker() {
        assertEquals(0, tracker.getTotalMissions());
    }

    @Test
    public void testAddMission() {

        FlightMission mission = new FlightMission(
                "TEST-001",
                "12/13/2026",
                "Scene",
                "Air 1",
                "Jane Smith",
                "John Doe",
                "Alex Johnson",
                "Accident Scene",
                "Mercy Medical Center"
        );

        tracker.addMission(mission);

        assertEquals(1, tracker.getTotalMissions());


    }


    @Test
    void getMission() {
        FlightMission mission = new FlightMission(
                "TEST-001",
                "12/13/2026",
                "Scene",
                "Air 1",
                "Jane Smith",
                "John Doe",
                "Alex Johnson",
                "Accident Scene",
                "Mercy Medical Center"
        );

        tracker.addMission(mission);
        assertEquals(mission, tracker.getMission(0));
    }

    @Test
    void testFindMissionByIDEmptyTracker() {

        FlightMission result = tracker.findMissionByID("TEST-001");

        assertNull(result);

    }

    @Test
    void testFindMissionByIDExistingMission() {

        FlightMission mission = new FlightMission(
                "TEST-001",
                "12/13/2026",
                "Scene",
                "Air 1",
                "Jane Smith",
                "John Doe",
                "Alex Johnson",
                "Accident Scene",
                "Mercy Medical Center"
        );

        tracker.addMission(mission);

        assertEquals(mission, tracker.findMissionByID("TEST-001"));


    }

    @Test
    void testFindIssueByIDExistingIssue() {

        PostFlightIssue issue = new PostFlightIssue(
                "ISS-001",
                "TEST-001",
                "Equipment",
                "Monitor malfunction",
                "High",
                "Open",
                "Maintenance",
                ""
        );

        tracker.addIssue(issue);

        assertEquals(issue, tracker.findIssueByID("ISS-001"));

    }
}