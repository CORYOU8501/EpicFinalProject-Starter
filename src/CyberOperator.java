/**
 * Operation Nightfall - Week 3
 * Cyber operator responsible for protecting mission
 * communications and monitoring network activity.
 */
public class CyberOperator extends Character {

    private String networkSector;

    public CyberOperator(String name, int power,
                         String networkSector) {

        super(name, power);
        this.networkSector = networkSector;
    }

    @Override
    public void performAction() {
        System.out.println(getName()
                + " is securing communications in "
                + networkSector
                + " and monitoring network threats.");
    }
}
