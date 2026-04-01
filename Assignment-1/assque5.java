class Match {

    String team1;
    String team2;

    Match(String t1, String t2) {
        team1 = t1;
        team2 = t2;
    }

    void showTeams() {
        System.out.println("Team 1: " + team1);
        System.out.println("Team 2: " + team2);
    }
}

class CricketMatch extends Match {

    int score1;
    int score2;

    CricketMatch(String t1, String t2, int s1, int s2) {
        super(t1, t2);
        score1 = s1;
        score2 = s2;
    }

    void displayResult() {
        System.out.println("Score of " + team1 + ": " + score1);
        System.out.println("Score of " + team2 + ": " + score2);

        if (score1 > score2) {
            System.out.println(team1 + " wins the match!");
        } else if (score2 > score1) {
            System.out.println(team2 + " wins the match!");
        } else {
            System.out.println("Match is a draw.");
        }
    }
}

public class assque5 {

    public static void main(String[] args) {

        if (args.length < 4) {
            System.out.println("Please provide: team1 team2 score1 score2");
            return;
        }

        String team1 = args[0];
        String team2 = args[1];
        int score1 = Integer.parseInt(args[2]);
        int score2 = Integer.parseInt(args[3]);

        CricketMatch match = new CricketMatch(team1, team2, score1, score2);

        match.showTeams();
        match.displayResult();
    }
}
