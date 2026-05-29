import java.io.*;
import java.util.*;

class HighscoreManager {
    private final String FILE_NAME = "highscores.txt";

    public void saveScore(String name, int score) {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            out.println(name + ";" + score);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
