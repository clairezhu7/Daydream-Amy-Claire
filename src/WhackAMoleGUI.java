import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.*;
import javax.swing.*;

public class WhackAMoleGUI extends JFrame implements ActionListener{
    private int numMoles, score, molesCompleted = 0;
    private int[][] coordinates = {{255, 282}, {375, 282}, {495, 282}, {615, 282}, {735, 282}, {255, 397}, {375, 397}, {495, 397}, {615, 397}, {735, 397}};
    private boolean[] isCoordinateTaken = new boolean[10];
    private Player player;

    private Color transparent = new Color(0, 0, 0, 0);
    private Font textFont = new Font("Gill Sans MT", Font.PLAIN, 25);
    private Font moleFont = new Font("Gill Sans MT", Font.PLAIN, 12);

    private Image backgroundImage = new ImageIcon(getClass().getResource("/WhackAMoleBackground.png")).getImage();
    private ImageIcon backgroundImage3 = new ImageIcon(getClass().getResource("/WhackAMoleTutorialBackground.png"));
    private ImageIcon moleImage = new ImageIcon(getClass().getResource("/Mole.png"));
    private JPanel backgroundPanel;
    private JLabel currentTotalLabel, updatedTotalLabel;
    private JButton beginButton, returnButton;
    private JButton[] moleButtons;
    
    public WhackAMoleGUI(Player p) {
        player = p;

        setTitle("whack-a-mole");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setSize(1100, 728);
        setLocationRelativeTo(null);
        setLayout(null);
        
        backgroundPanel = new JPanel(){
            @Override
            public void paintComponent(Graphics g){
                super.paintComponent(g);
                g.drawImage(backgroundImage, 0, 0, backgroundImage.getWidth(null), backgroundImage.getHeight(null), this);
            }
        };
        backgroundPanel.setPreferredSize(new Dimension(backgroundImage.getWidth(null), backgroundImage.getHeight(null)));
        backgroundPanel.setLayout(null);
        setContentPane(backgroundPanel);

        currentTotalLabel = new JLabel();
        updatedTotalLabel = new JLabel();

        JLabel[] labels = {currentTotalLabel, updatedTotalLabel};
        for (int i = 0; i < labels.length; i++){
            labels[i].setHorizontalAlignment(SwingConstants.CENTER);
            labels[i].setFont(textFont);
            labels[i].setBounds(550 + 75*i, 215 + 318*i, 100, 40);
            getContentPane().add(labels[i]);
        }
        currentTotalLabel.setText(String.valueOf(player.getAmount()));
        
        beginButton = new JButton();
        beginButton.setBounds(707, 210, 105, 55);

        returnButton = new JButton();
        returnButton.setBounds(951, 616, 115, 55);

        JButton[] buttons = {beginButton, returnButton};
        for (int i = 0; i < buttons.length; i++){
            buttons[i].setBorder(null);
            buttons[i].setFocusPainted(false);
            buttons[i].setContentAreaFilled(false);
            buttons[i].setBorderPainted(false);
            buttons[i].addActionListener(this);
            getContentPane().add(buttons[i]);
        }
        UIManager.put("Button.select", transparent);
      
        setVisible(true);

        new TutorialGUI(backgroundImage3).addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e){
                getNumMoles();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton)e.getSource();
        if (button == beginButton) {
            beginButton.setEnabled(false);
            whackMoles();
        } else if (button == returnButton){
            dispose();
            new CasinoGUI(player);
        } else {
            button.setEnabled(false);
            button.setVisible(false);
            score += Integer.parseInt(button.getText());
        }
    }

    private void getNumMoles(){
        String number = "";
        String errorMessage;
        while (!isInteger(number) || Integer.parseInt(number) < 1 || Integer.parseInt(number) > 10) {
            number = (String)JOptionPane.showInputDialog(null, "enter the number of moles you would like to whack (Max = 10): ", "How many moles??", JOptionPane.QUESTION_MESSAGE, null, null, null);
            if (number == null){
                return;
            } else if (!isInteger(number) || Integer.parseInt(number) < 0) {
                errorMessage = "your input must be a postive integer!";
            } else if (Integer.parseInt(number) > 10){
                errorMessage = "you cannot whack more than 10 moles!";
            } else {
                break;
            }
            JOptionPane.showMessageDialog(null, errorMessage, "Oops...", JOptionPane.ERROR_MESSAGE);
        }
        numMoles = Integer.parseInt(number);
        generateMoles();
    }

    private void generateMoles(){
        moleButtons = new JButton[numMoles];
        for (int i = 0; i < numMoles; i++){
            moleButtons[i] = new JButton();
            moleButtons[i].setPreferredSize(new Dimension(moleImage.getIconWidth(), moleImage.getIconHeight()));
            moleButtons[i].setIcon(moleImage);
            moleButtons[i].setBorder(null);
            moleButtons[i].setFocusPainted(false);
            moleButtons[i].setContentAreaFilled(false);
            moleButtons[i].setBorderPainted(false);
            moleButtons[i].setFont(moleFont);
            moleButtons[i].setHorizontalAlignment(SwingConstants.CENTER);
            moleButtons[i].setVerticalAlignment(SwingConstants.CENTER);
            moleButtons[i].setHorizontalTextPosition(SwingConstants.RIGHT);
            moleButtons[i].setVerticalTextPosition(SwingConstants.TOP);
            moleButtons[i].addActionListener(this);
            moleButtons[i].setVisible(false);
            getContentPane().add(moleButtons[i]);
        }
    }

    private void whackMoles(){
        int randomPosition = 0;
        for (int i = 0; i < numMoles; i++){  

            int randomScore = (int)(Math.random()*41) - 20;
            moleButtons[i].setText(String.valueOf(randomScore));
            moleButtons[i].repaint();
            moleButtons[i].revalidate();

            while (isCoordinateTaken[randomPosition]) {
                randomPosition = (int)(Math.random()*10);
            }
            isCoordinateTaken[randomPosition] = true;
            moleButtons[i].setBounds(coordinates[randomPosition][0], coordinates[randomPosition][1], 110, 110);

            final int index = i;
            final int currentPosition = randomPosition;

            int baseDelay = 500;
            int appearInterval = 800;

            Timer timer = new Timer(baseDelay + i * appearInterval, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    moleButtons[index].setVisible(true);
                    Timer disappearTimer = new Timer(3000, ev -> {
                        moleButtons[index].setVisible(false);
                        isCoordinateTaken[currentPosition] = false;
                        molesCompleted++;

                        if (molesCompleted == numMoles){
                            getResult();
                        }
                    });
                    disappearTimer.setRepeats(false);
                    disappearTimer.start();
                }
            });
            timer.setRepeats(false);
            timer.start();
        }
    }

    private void getResult(){
        player.updateMoney(score);
        updatedTotalLabel.setText(String.valueOf(player.getAmount()));

        try {
            Thread.sleep(500);
        } catch (InterruptedException err) {
            System.err.println("Error: " + err);
        }

        if (score >= 0) {
            JOptionPane.showMessageDialog(null, "congratulations, you've earned a score of " + score + "! $" + score + " has been added to your account.", "congrats!", JOptionPane.DEFAULT_OPTION);
        } else {
            JOptionPane.showMessageDialog(null, "unfortunately, you had a score of " + score + "... $" + score + " has been removed from your account.", "nooo...", JOptionPane.DEFAULT_OPTION);
        }
    }

    private boolean isInteger(String number){
        if (number == null) {
            return false;
        } else {
            try {
                Integer.parseInt(number);
                return true;
            } catch (NumberFormatException e) {
                return false;
            }
        }
    }
}