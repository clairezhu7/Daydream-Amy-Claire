import java.awt.Font;
import javax.swing.*;
import java.awt.event.*;

public class CasinoGUI extends JFrame {
    ImageIcon backgroundImage = new ImageIcon(getClass().getResource("/CasinoBackground.png"));
    JLabel backgroundLabel = new JLabel();
    JButton coinflipButton = new JButton();
    JButton numbersGameButton = new JButton();
    JButton whackAMoleButton = new JButton();
    JButton exitButton = new JButton();
    JLabel currentAmount = new JLabel();
    Player player;
    private Font font = new Font("Gill Sans MT", Font.PLAIN, 20);
   
    public CasinoGUI(Player p) {
        player = p;
        setTitle("casino");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setSize(1100, 728);
        setLocationRelativeTo(null);
        setLayout(null);
       
        currentAmount.setText(String.valueOf(p.getAmount()));
        currentAmount.setBounds(585, 204, 170, 60);
        currentAmount.setFont(font);
        add(currentAmount);
       
        coinflipButton.setBounds(445, 295, 215, 75);
        coinflipButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new CoinFlipGUI(player);
                dispose();
            }
        });
        coinflipButton.setContentAreaFilled(false);
        coinflipButton.setBorderPainted(false);  
        coinflipButton.setFocusPainted(false);
        add(coinflipButton);
       
        numbersGameButton.setBounds(445, 412, 215, 75);
        numbersGameButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new NumbersGameGUI(p);
                dispose();
            }
        });
        numbersGameButton.setContentAreaFilled(false);
        numbersGameButton.setBorderPainted(false);  
        numbersGameButton.setFocusPainted(false);
        add(numbersGameButton);
       
        whackAMoleButton.setBounds(445, 528, 215, 75);
        whackAMoleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new WhackAMoleGUI(player);
                dispose();
            }
        });
        whackAMoleButton.setContentAreaFilled(false);
        whackAMoleButton.setBorderPainted(false);  
        whackAMoleButton.setFocusPainted(false);
        add(whackAMoleButton);
       
        backgroundLabel.setIcon(backgroundImage);
        backgroundLabel.setBounds(0, 0, 1100, 700);
       
        exitButton.setBounds(952, 615, 115, 60);
        exitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        exitButton.setContentAreaFilled(false);
        exitButton.setBorderPainted(false);  
        exitButton.setFocusPainted(false);
        add(exitButton);
       
        add(backgroundLabel);
        setVisible(true);
    }
}
