package app;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;

public class Scorecard
{
    private static final Comparator<Innings> FAST_SCORER_ORDER =
            Comparator.comparingInt(Innings::strikeRate)
                    .reversed()
                    .thenComparing(Innings::getName);

    private final List<Innings> innings = new ArrayList<>();

    public void add(Innings entry)
    {
        innings.add(Objects.requireNonNull(entry, "entry"));
    }

    public int totalRuns()
    {
        return sumRuns(innings.stream());
    }

    public int parallelTotalRuns()
    {
        return sumRuns(innings.parallelStream());
    }

    public int highestScore()
    {
        return innings.stream()
                .map(Innings::getRuns)
                .reduce(0, Integer::max);
    }

    public List<String> fastScorers(int minStrikeRate)
    {
        return fastScorersFrom(innings.stream(), minStrikeRate);
    }

    public List<String> parallelFastScorers(int minStrikeRate) 
    {
        return fastScorersFrom(innings.parallelStream(), minStrikeRate);
    }

    public Map<String, Integer> scoreboard() 
    {
        Map<String, Integer> board = new LinkedHashMap<>();
        innings.forEach(entry -> board.put(entry.getName(), entry.getRuns()));
        return board;
    }

    public List<String> ducks() 
    {
        return innings.stream()
                .filter(Innings::isDuck)
                .map(Innings::getName)
                .toList();
    }

    private static int sumRuns(Stream<Innings> source)
    {
        return source
                .map(Innings::getRuns)
                .reduce(0, Integer::sum);
    }

    private static List<String> fastScorersFrom(Stream<Innings> source, int minStrikeRate)
    {
        return source
                .filter(entry -> entry.strikeRate() >= minStrikeRate)
                .sorted(FAST_SCORER_ORDER)
                .map(Innings::getName)
                .toList();
    }
}