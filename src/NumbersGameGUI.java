import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.*;
import javax.swing.*;

public class NumbersGameGUI extends JFrame implements ActionListener{
    private int numberOfNumbers, sum;
    private Player player;

    private Color transparent = new Color(0, 0, 0, 0);
    private Font textFont = new Font("Gill Sans MT", Font.PLAIN, 25);
    private Font numberFont = new Font("Gill Sans MT", Font.BOLD, 100);

    private Image backgroundImage = new ImageIcon(getClass().getResource("/NumbersGameBackground.png")).getImage();
    private ImageIcon backgroundImage2 = new ImageIcon(getClass().getResource("/NumbersGameTutorialBackground.png"));
    private ImageIcon questionMarkIcon = new ImageIcon(getClass().getResource("/QuestionMarkIcon.png"));
    private JPanel backgroundPanel;
    private JButton beginButton, returnButton;
    private JLabel currentTotalLabel, updatedTotalLabel, numbersLabel; 

    public NumbersGameGUI(Player p) {
        player = p;

        setTitle("numbers game");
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
        numbersLabel = new JLabel();

        JLabel[] labels = {currentTotalLabel, updatedTotalLabel, numbersLabel};
        for (int i = 0; i < labels.length; i++){
            labels[i].setHorizontalAlignment(SwingConstants.CENTER);
            if (i < 2) {
                labels[i].setFont(textFont);
                labels[i].setBounds(625, 215 + 318*i, 100, 40);
            } else {
                labels[i].setFont(numberFont);
                labels[i].setBounds(backgroundImage.getWidth(null) / 2 - 87, 387, 200, 80);
            }
            getContentPane().add(labels[i]);
        }
        currentTotalLabel.setText(String.valueOf(player.getAmount()));

        beginButton = new JButton();
        beginButton.setBounds(backgroundImage.getWidth(null) / 2 - 58, 273, 135, 55);

        returnButton = new JButton();
        returnButton.setBounds(backgroundImage.getWidth(null) - 150, backgroundImage.getHeight(null) - 82, 120, 51);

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
        
        new TutorialGUI(backgroundImage2).addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e){
                getNumberOfNumbers();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton)e.getSource();
        if (button == beginButton){
            beginButton.setEnabled(false);
            addNumbers();
        } else if (button == returnButton){
            dispose();
            new CasinoGUI(player);
        }   
    }

    private void getNumberOfNumbers() {
        Integer[] choices = {2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        Integer userChoice = (Integer)JOptionPane.showInputDialog(null, "how many numbers would you like to calculate with?", "number of numbers...?", JOptionPane.QUESTION_MESSAGE, null, choices, choices[0]);
        
        if (userChoice == null){
            numberOfNumbers = 0;
        } 
        else {
            numberOfNumbers = userChoice;
        }
    } 

    private void addNumbers() {
        returnButton.setEnabled(false);
        Timer timer = new Timer(700, new ActionListener() {
            int numberCount = 0;
            
            @Override
            public void actionPerformed(ActionEvent e){
                Timer timer = (Timer)e.getSource();
                if (numberCount == numberOfNumbers){
                    timer.stop();
                    numbersLabel.setText("");
                    try {
                        Thread.sleep(700);
                    } catch (InterruptedException err) {
                        System.err.println("Error: " + err);
                    }
                    getResult();
                    return;
                }
                int randomInt = (int) (Math.random() * 41) - 20;
                sum += randomInt;
                numbersLabel.setText(String.valueOf(randomInt));
                numberCount++;
            }
        });
        timer.start();
        returnButton.setEnabled(true);
    }
    
    private void getResult() {
        String answer = (String)JOptionPane.showInputDialog(null, "enter the sum of all displayed numbers:", "uhh... What was that one number again?", JOptionPane.QUESTION_MESSAGE, questionMarkIcon, null, null);
        if (isInteger(answer) && Integer.parseInt(answer) == sum){
            player.updateMoney(Math.abs(sum));
        } else {
            player.updateMoney(-Math.abs(sum));
        }
        updatedTotalLabel.setText(String.valueOf(player.getAmount()));

        try {
            Thread.sleep(500);
        } catch (InterruptedException err) {
            System.err.println("Error: " + err);
        }

        if (isInteger(answer) && Integer.parseInt(answer) == sum){
            JOptionPane.showMessageDialog(null, "congratulations, you are correct! $" + Math.abs(sum) + " has been added to your account.", "congrats!", JOptionPane.DEFAULT_OPTION);
        } else {
            JOptionPane.showMessageDialog(null, "unfortunately, you lost. the correct answer was " + sum + ". $" + Math.abs(sum) + " has been removed from your account.", "nooo...", JOptionPane.DEFAULT_OPTION);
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
