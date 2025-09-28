import javax.swing.*;

public class TutorialGUI extends JFrame {
    private ImageIcon bg;
    
    ImageIcon backgroundImage = new ImageIcon(getClass().getResource(""));
    JLabel backgroundLabel = new JLabel();

    public TutorialGUI(ImageIcon png) {
        bg = png;
        setTitle("tutorial");
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);
        setSize(750, 528);
        setLocationRelativeTo(null);
        setLayout(null);
        setAlwaysOnTop(true);
        backgroundLabel.setIcon(bg);
        backgroundLabel.setBounds(0, 0, 750, 500);
        add(backgroundLabel);

        setVisible(true);
    }
}
