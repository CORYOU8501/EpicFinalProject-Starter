/**
 * Operation Nightfall - Week 3
 * Parent class for all mission operators.
 * Stores the attributes and behaviors shared by operators.
 */
public class Character {

    private String name;
    private int power;

    public Character(String name, int power) {
        this.name = name;
        this.power = power;
    }

    public String getName() {
        return name;
    }

    public int getPower() {
        return power;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public String getSummary() {
        return "Character: " + name + " | Power: " + power;
    }

    // Default behavior that specialized operators can override.
    public void performAction() {
        System.out.println(name + " is awaiting mission orders.");
    }
}
