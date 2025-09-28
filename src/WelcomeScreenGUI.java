import javax.swing.*;
import java.awt.event.*;

public class WelcomeScreenGUI extends JFrame {
    Player player = new Player();

    ImageIcon backgroundImage = new ImageIcon(getClass().getResource("/WelcomeScreenBackground.png"));
    JLabel backgroundLabel = new JLabel();
    JButton playButton = new JButton();
    JButton exitButton = new JButton();
    
    public WelcomeScreenGUI() {
        setTitle("welcome to the casino");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setSize(1100, 728);
        setLocationRelativeTo(null);
        setLayout(null);
        
        backgroundLabel.setIcon(backgroundImage);
        backgroundLabel.setBounds(0, 0, 1100, 700);
        
        playButton.setBounds(480, 375, 115, 60);
        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CasinoGUI(player);
                dispose();
            }
        });
        
        playButton.setContentAreaFilled(false); 
        playButton.setBorderPainted(false);   
        playButton.setFocusPainted(false); 
        add(playButton);
        
        add(backgroundLabel);
        setVisible(true);
    }
}
