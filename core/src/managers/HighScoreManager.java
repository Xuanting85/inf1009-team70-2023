package managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import java.util.ArrayList;
import java.util.Collections;

public class HighScoreManager {

    private static final String HIGH_SCORES_KEY = "high_scores";
    private static final int MAX_HIGH_SCORES = 3;

    private Preferences preferences;

    public HighScoreManager() {
        preferences = Gdx.app.getPreferences("MyGamePreferences");
    }

    public void saveScore(int score) {
        // Get the current high scores from preferences
        String highScoresString = preferences.getString(HIGH_SCORES_KEY, "");
        ArrayList<Integer> highScores = new ArrayList<Integer>();
        for (String scoreString : highScoresString.split(",")) {
            if (!scoreString.isEmpty()) {
                highScores.add(Integer.parseInt(scoreString));
            }
        }
        // Add the new score to the list of high scores
        highScores.add(score);
        // Sort the high scores in descending order
        Collections.sort(highScores, Collections.reverseOrder());
        // Remove any scores beyond the maximum allowed
        while (highScores.size() > MAX_HIGH_SCORES) {
            highScores.remove(highScores.size() - 1);
        }
        // Save the updated high scores to preferences
        StringBuilder highScoresBuilder = new StringBuilder();
        for (int i = 0; i < highScores.size(); i++) {
            highScoresBuilder.append(highScores.get(i));
            if (i < highScores.size() - 1) {
                highScoresBuilder.append(",");
            }
        }
        preferences.putString(HIGH_SCORES_KEY, highScoresBuilder.toString());
        preferences.flush();
    }

    public ArrayList<String> getHighScores() {
        // Get the current high scores from preferences
        String highScoresString = preferences.getString(HIGH_SCORES_KEY, "");
        ArrayList<Integer> highScores = new ArrayList<Integer>();
        for (String scoreString : highScoresString.split(",")) {
            if (!scoreString.isEmpty()) {
                highScores.add(Integer.parseInt(scoreString));
            }
        }
        // Create a list of strings in the format "Attempt no.: Score"
        ArrayList<String> highScoreStrings = new ArrayList<String>();
        for (int i = 0; i < highScores.size(); i++) {
            int attemptNo = i + 1;
            int score = highScores.get(i);
            highScoreStrings.add("Attempt " + attemptNo + ": " + score);
        }
        return highScoreStrings;
    }

}
