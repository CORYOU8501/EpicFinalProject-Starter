import java.util.Random;

public class MissionControl {

    private int health = 100;
    private int xp = 0;
    private int credits = 0;
    private int completedMissions = 0;
    private int attemptedMissions = 0;

    private final Random random = new Random();

    public void launchMission(int choice) {

        if (health < 30) {
            System.out.println("Deployment denied. Medical recovery required.");
            return;
        }

        String missionName;
        int successRate;
        int reward;
        int damage;

        switch (choice) {
            case 1:
                missionName = "Silent Watch";
                successRate = 90;
                reward = 50;
                damage = 10;
                break;

            case 2:
                missionName = "Broken Signal";
                successRate = 75;
                reward = 100;
                damage = 20;
                break;

            case 3:
                missionName = "Midnight Extraction";
                successRate = 60;
                reward = 150;
                damage = 30;
                break;

            default:
                System.out.println("Invalid mission selection.");
                return;
        }

        attemptedMissions++;

        System.out.println("\n===== NIGHTFALL MISSION REPORT =====");
        System.out.println("Operation: " + missionName);
        System.out.println("Operator deployed...");

        int roll = random.nextInt(100) + 1;

        if (roll <= successRate) {
            completedMissions++;
            xp += reward;
            credits += reward / 2;
            health -= damage / 2;

            System.out.println("Status: Objective secured!");
            System.out.println("XP earned: " + reward);
            System.out.println("Credits earned: " + reward / 2);
            System.out.println("Health lost: " + damage / 2);

        } else {
            health -= damage;
            xp += 10;

            System.out.println("Status: Mission compromised.");
            System.out.println("Health lost: " + damage);
            System.out.println("Experience earned: 10 XP");
        }

        health = Math.max(0, health);

        displayStatus();
    }

    public void recoverOperator() {

        int previousHealth = health;

        health = Math.min(100, health + 40);

        System.out.println("\n===== MEDICAL STATION =====");
        System.out.println("Medical treatment complete.");
        System.out.println("Health restored: "
                + (health - previousHealth));

        displayStatus();
    }

    public void displayStatus() {

        int level = 1 + xp / 100;

        System.out.println("\n===== OPERATOR STATUS =====");
        System.out.println("Health: " + health + "/100");
        System.out.println("XP: " + xp);
        System.out.println("Level: " + level);
        System.out.println("Credits: " + credits);
        System.out.println("Missions attempted: " + attemptedMissions);
        System.out.println("Missions completed: " + completedMissions);
        System.out.println("===========================");
    }
}
