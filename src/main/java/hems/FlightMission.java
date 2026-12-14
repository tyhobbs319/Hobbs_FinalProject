/**
 * Author: Ty Hobbs
 * Class: FlightMission
 * Description:
 * Represents a completed Helicopter Emergency Medical Services
 * (HEMS) flight mission. Stores mission details including the
 * mission ID, date, mission type, aircraft, crew members, pilot,
 * origin, and destination.
 */
package hems;

public class FlightMission {
    // Instance variables
    private String missionID;
    private String date;
    private String missionType;
    private String aircraft;
    private String crew1;
    private String crew2;
    private String pilot;
    private String origin;
    private String destination;


    //Flight mission constructor
    public FlightMission(String missionID, String date,
                         String missionType, String aircraft,
                         String crew1, String crew2, String pilot,
                         String origin, String destination) {

        this.missionID = missionID;
        this.date = date;
        this.missionType = missionType;
        this.aircraft = aircraft;
        this.crew1 = crew1;
        this.crew2 = crew2;
        this.pilot = pilot;
        this.origin = origin;
        this.destination = destination;
    }

    //Getters
    public String getMissionID() {
        return missionID;
    }

    public String getDate() {
        return date;
    }

    public String getMissionType() {
        return missionType;
    }

    public String getAircraft() {
        return aircraft;
    }

    public String getCrew1() {
        return crew1;
    }

    public String getCrew2() {
        return crew2;
    }

    public String getPilot() {
        return pilot;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    //Setters


    public void setDate(String date) {
        this.date = date;
    }

    public void setMissionType(String missionType) {
        this.missionType = missionType;
    }

    public void setAircraft(String aircraft) {
        this.aircraft = aircraft;
    }

    public void setCrew1(String crew1) {
        this.crew1 = crew1;
    }

    public void setCrew2(String crew2) {
        this.crew2 = crew2;
    }

    public void setPilot(String pilot) {
        this.pilot = pilot;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }


    // Returns formatted flight mission information
    public String getMissionInfo() {
        return "╔════════════════════════════════════════╗\n" +
                "           🚁 FLIGHT MISSION RECORD\n" +
                "╚════════════════════════════════════════╝\n" +
                "🔢 Mission ID: " + missionID + "\n" +
                "📅 Date: " + date + "\n" +
                "🚑 Mission Type: " + missionType + "\n" +
                "🚁 Aircraft: " + aircraft + "\n" +
                "🧑‍⚕️ Crew Member 1: " + crew1 + "\n" +
                "🧑‍⚕️ Crew Member 2: " + crew2 + "\n" +
                "👨‍✈️ Pilot: " + pilot + "\n" +
                "📍 Origin: " + origin + "\n" +
                "🏥 Destination: " + destination + "\n" +
                "══════════════════════════════════════════";
    }


}
