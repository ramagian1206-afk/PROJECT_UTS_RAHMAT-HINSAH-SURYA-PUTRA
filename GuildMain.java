public class GuildMain {

    public static void main(String[] args) {

        Agent[] agents = {
                new Hacker("Zero", 100),
                new Cyborg("Titan", 150)
        };

        System.out.println("=== Ultimate Skill ===");

        for (Agent a : agents) {
            a.ultimateSkill();

            // cek apakah object implements Hackable
            if (a instanceof Hackable) {

                // downcasting
                Hackable h = (Hackable) a;
                h.bypassFirewall();
            }

            System.out.println();
        }

        System.out.println("=== Simulasi Damage ===");

        try {

            System.out.println("HP Awal Zero : " + agents[0].getHp());

            // serang sampai minus
            agents[0].setHp(-50);

        } catch (DeadAgentException e) {

            System.out.println("Exception Tertangkap!");
            System.out.println(e.getMessage());

        }

        System.out.println("Program selesai tanpa crash.");
    }
}
