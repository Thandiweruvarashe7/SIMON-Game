package simon;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ScoreManager {
    private List<Integer> topScores = new ArrayList<>();
    private final String FILE_NAME = "scores.txt";

    public ScoreManager() {
        loadScoresFromFile(); // Load existing data as soon as the manager is created
    }

    public void addScore(int score) {
        topScores.add(score);
        Collections.sort(topScores, Collections.reverseOrder());
        if (topScores.size() > 10) topScores.remove(10);
        saveScoresToFile(); // Save immediately after a new score is added
    }

    private void saveScoresToFile() {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Integer s : topScores) {
                out.println(s);
            }
        } catch (IOException e) {
            System.err.println("Could not save scores: " + e.getMessage());
        }
    }

    private void loadScoresFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                topScores.add(Integer.parseInt(line.trim()));
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Could not load scores: " + e.getMessage());
        }
    }

    public String getTopScoresString() {
        StringBuilder sb = new StringBuilder("Top 10 Scores:\n");
        for (int i = 0; i < topScores.size(); i++) {
            sb.append((i + 1)).append(". ").append(topScores.get(i)).append("\n");
        }
        return sb.isEmpty() ? "No scores yet!" : sb.toString();
    }
}
