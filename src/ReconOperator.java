/**
 * Operation Nightfall - Week 3
 * Reconnaissance operator responsible for gathering
 * intelligence before a mission begins.
 */
public class ReconOperator extends Character {

    private String surveillanceArea;

    public ReconOperator(String name, int power,
                         String surveillanceArea) {

        super(name, power);
        this.surveillanceArea = surveillanceArea;
    }

    @Override
    public void performAction() {
        System.out.println(getName()
                + " is scanning " + surveillanceArea
                + " and reporting mission intelligence.");
    }
}
