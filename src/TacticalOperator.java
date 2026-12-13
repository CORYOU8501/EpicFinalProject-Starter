/**
 * Operation Nightfall - Week 3
 * Represents a tactical support operator assigned to a mission.
 * Inherits shared character attributes from the parent class.
 */
public class TacticalOperator extends Character {

    private String specialty;
    private int readinessLevel;
    private String missionZone;

    // Constructor
    public TacticalOperator(String callSign, String specialty,
                            int readinessLevel, String missionZone) {

        super(callSign, readinessLevel);

        this.specialty = specialty;
        this.readinessLevel = readinessLevel;
        this.missionZone = missionZone;
    }

    // Getters and setters
    public String getCallSign() {
        return getName();
    }

    public void setCallSign(String callSign) {
        setName(callSign);
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public int getReadinessLevel() {
        return readinessLevel;
    }

    public void setReadinessLevel(int readinessLevel) {
        this.readinessLevel = readinessLevel;
    }

    public String getMissionZone() {
        return missionZone;
    }

    public void setMissionZone(String missionZone) {
        this.missionZone = missionZone;
    }

    // Display the operator's mission information.
    public void displayOperator() {
        System.out.println("----------------------------");
        System.out.println("Call Sign: " + getCallSign());
        System.out.println("Specialty: " + specialty);
        System.out.println("Readiness: " + readinessLevel + "%");
        System.out.println("Mission Zone: " + missionZone);
        System.out.println("----------------------------");
    }

    // Specialized behavior for tactical operators.
    @Override
    public void performAction() {
        System.out.println(getCallSign()
                + " is coordinating tactical support in "
                + missionZone + ".");
    }
}
