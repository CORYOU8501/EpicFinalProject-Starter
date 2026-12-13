import java.util.Random;

/**
 * Operation Nightfall - Week 4
 * Manages tactical missions, operator health,
 * experience, credits, and mission progression.
 */
public class MissionControl {

    // Tracks the operator's current stats throughout gameplay.
    private int health = 100;
    private int xp = 0;
    private int credits = 0;
    private int completedMissions = 0;
    private int attemptedMissions = 0;

    // Generates unpredictable mission outcomes.
    private final Random random = new Random();

    public void launchMission(int choice) {

        // Prevents deployment when operator health is too low.
        if (health < 30) {
            System.out.println("Deployment denied. Medical recovery required.");
            return;
        }

        String missionName;
        int successRate;
        int reward;
        int damage;

        // Assigns different risks and rewards to each mission.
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

        // Records each valid mission attempt.
        attemptedMissions++;

        System.out.println("\n===== NIGHTFALL MISSION REPORT =====");
        System.out.println("Operation: " + missionName);
        System.out.println("Operator deployed...");

        // Determines whether the mission succeeds or fails.
        int roll = random.nextInt(100) + 1;

        if (roll <= successRate) {

            // Rewards successful missions and applies minor damage.
            completedMissions++;
            xp += reward;
            credits += reward / 2;
            health -= damage / 2;

            System.out.println("Status: Objective secured!");
            System.out.println("XP earned: " + reward);
            System.out.println("Credits earned: " + reward / 2);
            System.out.println("Health lost: " + damage / 2);

        } else {

            // Failed missions cause damage but still award experience.
            health -= damage;
            xp += 10;

            System.out.println("Status: Mission compromised.");
            System.out.println("Health lost: " + damage);
            System.out.println("Experience earned: 10 XP");
        }

        // Prevents health from dropping below zero.
        health = Math.max(0, health);

        displayStatus();
    }

    // Restores operator health between deployments.
    public void recoverOperator() {

        int previousHealth = health;

        // Prevents medical recovery from exceeding maximum health.
        health = Math.min(100, health + 40);

        System.out.println("\n===== MEDICAL STATION =====");
        System.out.println("Medical treatment complete.");
        System.out.println("Health restored: "
                + (health - previousHealth));

        displayStatus();
    }

    // Displays the operator's current stats and mission progress.
    public void displayStatus() {

        // The operator gains one level for every 100 XP earned.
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
