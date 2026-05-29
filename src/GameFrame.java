import javax.swing.*;
import java.io.*;
import java.util.*;

public class GameFrame extends JFrame {

    public GameFrame() {
        // Grundlegende Einstellungen für das Fenster:
        this.setTitle("Snake Game - Java GUI Projekt");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);

        // Wir starten mit dem LoginPanel:
        this.add(new LoginPanel(this));

        this.pack(); // Passt die Fenstergröße an den Inhalt an.
        this.setVisible(true);
        this.setLocationRelativeTo(null); //Zentriert das Fenster auf dem Bildschirm.
    }

    // Diese Methode wechselt von Login zum Spiel:
    public void startGame(String playerName) {
        this.getContentPane().removeAll();
        this.add(new GamePanel(playerName));
        this.revalidate(); // Aktualisiert die Struktur des Fensters.
        this.repaint();
        this.pack();
        this.getContentPane().getComponent(0).requestFocus(); // Aktiviert die Tastatursteuerung.
    }

    // Methode für den Highscore-Button:
    public void showHighscores() {
        StringBuilder scoreList = new StringBuilder("--- TOP SCORES ---\n");
        File file = new File("highscores.txt");

        if (!file.exists()) {
            JOptionPane.showMessageDialog(this, "Noch keine Highscores vorhanden!");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {

                scoreList.append(line.replace(";", ": ")).append("\n");
            }


            JTextArea textArea = new JTextArea(scoreList.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new java.awt.Dimension(250, 400));

            JOptionPane.showMessageDialog(this, scrollPane, "Highscore Liste", JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Fehler beim Laden der Datei!");
        }
    }
}
