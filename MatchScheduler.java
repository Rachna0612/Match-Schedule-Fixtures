import java.util.*;

public class MatchScheduler {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of teams: ");
        int n = sc.nextInt();
        sc.nextLine();

        ArrayList<String> teams = new ArrayList<>();

        // Input team names
        for (int i = 0; i < n; i++) {
            System.out.print("Enter team name " + (i + 1) + ": ");
            teams.add(sc.nextLine());
        }

        // If odd number of teams → add BYE
        if (teams.size() % 2 != 0) {
            teams.add("BYE");
        }

        int totalTeams = teams.size();
        int rounds = totalTeams - 1;
        int matchesPerRound = totalTeams / 2;

        System.out.println("\n========== MATCH FIXTURES ==========");

        // Round Robin Fixture Generation
        for (int round = 1; round <= rounds; round++) {

            System.out.println("\n--- Round " + round + " ---");

            for (int i = 0; i < matchesPerRound; i++) {
                String home = teams.get(i);
                String away = teams.get(totalTeams - 1 - i);

                if (!home.equals("BYE") && !away.equals("BYE")) {
                    System.out.println(home + " vs " + away);
                }
            }

            // Rotate teams (except the first)
            String lastTeam = teams.remove(teams.size() - 1);
            teams.add(1, lastTeam);
        }

        sc.close();
    }
}
