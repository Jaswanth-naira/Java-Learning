package app;
import java.util.List;

public class Main
{
    public static void main(String[] args) 
    {
        Scorecard scorecard = new Scorecard();
        scorecard.add(new Innings("Dhruv", 30, 20));
        scorecard.add(new Innings("Bala", 12, 15));
        scorecard.add(new Innings("Chetan", 82, 60));
        scorecard.add(new Innings("Arjun", 45, 30));
        scorecard.add(new Innings("Eshan", 0, 0));
        scorecard.add(new Innings("Farhan", 25, 12));

        System.out.println("Total runs: " + scorecard.totalRuns());
        System.out.println("Highest score: " + scorecard.highestScore());
        System.out.println("Strike rate 150+: " + scorecard.fastScorers(150));
        System.out.println("Strike rate 300+: " + scorecard.fastScorers(300));

        scorecard.add(new Innings("Gopal", 0, 3));
        scorecard.add(new Innings("Hari", 0, 1));

        System.out.println("Scoreboard:");
        scorecard.scoreboard().forEach((name, runs) -> System.out.println(name + ": " + runs));

        System.out.println("Ducks: " + scorecard.ducks());

        Scorecard season = new Scorecard();
        for (int i = 1; i <= 10000; i++)
        {
            season.add(new Innings("B" + i, i % 150, i % 100 + 1));
        }

        List<String> fast300 = season.fastScorers(300);
        List<String> parallelFast300 = season.parallelFastScorers(300);

        System.out.println("Season total: " + season.totalRuns());
        System.out.println("Parallel total: " + season.parallelTotalRuns());
        System.out.println("Fast scorers 300+: " + fast300.size());
        System.out.println("Same fast scorers: " + fast300.equals(parallelFast300));
    }
}