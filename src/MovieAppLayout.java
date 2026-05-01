import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// Main class
public class MovieAppLayout {

    public static void main(String[] args) {

        // Create frame (window)
        JFrame frame = new JFrame("Movie App");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Use BorderLayout
        frame.setLayout(new BorderLayout());

        // Top header label
        JLabel header = new JLabel("Now Playing", JLabel.CENTER);

        // Center content label
        JLabel content = new JLabel("Movie: Avengers", JLabel.CENTER);

        // Bottom panel will hold message + button
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new GridLayout(2, 1)); // 2 rows, 1 column

        // Result message appears here
        JLabel resultLabel = new JLabel("", JLabel.CENTER);

        // Button
        JButton playButton = new JButton("Play Movie");

        // Button click logic
        playButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                // Update message when button is clicked
                resultLabel.setText("Playing movie... Enjoy!");
            }
        });

        // Add components to bottom panel
        bottomPanel.add(resultLabel);
        bottomPanel.add(playButton);

        // Add everything to frame
        frame.add(header, BorderLayout.NORTH);
        frame.add(content, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Make window visible
        frame.setVisible(true);
    }
}