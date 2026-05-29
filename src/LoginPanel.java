import javax.swing.*;
import java.awt.*;

public class LoginPanel extends JPanel {
    public LoginPanel(GameFrame frame) {
        this.setPreferredSize(new Dimension(600, 600));
        this.setLayout(null);
        this.setBackground(Color.DARK_GRAY);

        JTextField nameField = new JTextField();
        nameField.setBounds(200, 240, 200, 30);
        this.add(nameField);

        JButton startButton = new JButton("Spiel starten");
        startButton.setBounds(200, 280, 200, 30);
        this.add(startButton);


        JButton scoreButton = new JButton("Highscores anzeigen");
        scoreButton.setBounds(200, 320, 200, 30);
        this.add(scoreButton);

        startButton.addActionListener(e -> {
            if (!nameField.getText().isEmpty()) frame.startGame(nameField.getText());
        });

        scoreButton.addActionListener(e -> frame.showHighscores());
    }
}

