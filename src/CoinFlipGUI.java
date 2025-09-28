import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.*;

public class CoinFlipGUI extends JFrame implements ActionListener{
    private Player player;
    private int betAmount, headsOrTails, coinFlip;
    private boolean isButtonPressed;

    private Image background = new ImageIcon(getClass().getResource("/CoinflipBackground.png")).getImage(); // enter image url
    private ImageIcon coinHeads = new ImageIcon(getClass().getResource("/CoinHeads.png"));
    private ImageIcon coinTails = new ImageIcon(getClass().getResource("/CoinTails.png"));
    private ImageIcon coinIcon = new ImageIcon(getClass().getResource("/CoinIcon.png"));
    private Color transparent = new Color(0, 0, 0, 0);
    private Font font = new Font("Gill Sans MT", Font.PLAIN, 25);
    ImageIcon backgroundImage1 = new ImageIcon(getClass().getResource("/CoinflipTutorialBackground.png"));

    private JPanel backgroundPanel;
    private JButton coinBTN, returnBTN;
    private JLabel currentTotalLabel, betAmountLabel, choiceLabel, updatedTotalLabel;

    public CoinFlipGUI(Player p){
        player = p;

        setTitle("Coin Flip");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(null);

        backgroundPanel = new JPanel(){
            @Override
            public void paintComponent(Graphics g){
                super.paintComponent(g);
                g.drawImage(background, 0, 0, background.getWidth(null), background.getHeight(null), this);
            }
        };
        backgroundPanel.setPreferredSize(new Dimension(background.getWidth(null), background.getHeight(null)));
        backgroundPanel.setLayout(null);
        setContentPane(backgroundPanel);

        currentTotalLabel = new JLabel();
        betAmountLabel = new JLabel();
        choiceLabel = new JLabel();
        updatedTotalLabel = new JLabel();
        JLabel[] labels = {currentTotalLabel, betAmountLabel, choiceLabel, updatedTotalLabel};
        int[] xAxisLabels = {350, 500, 300, 600};
        for (int i = 0; i < labels.length; i++){
            labels[i].setFont(font);
            labels[i].setHorizontalAlignment(SwingConstants.CENTER);
            labels[i].setBounds(xAxisLabels[i], 230 + 101 * i, 100, 40);
            getContentPane().add(labels[i]);
        }

        currentTotalLabel.setText(String.valueOf(player.getAmount()));

        coinBTN = new JButton(coinHeads);
        coinBTN.setDisabledIcon(coinTails);
        coinBTN.setBounds(background.getWidth(null)/4*3 - coinHeads.getIconWidth()/2, background.getHeight(null)/2 - coinHeads.getIconHeight()/2, coinHeads.getIconWidth(), coinHeads.getIconHeight());

        returnBTN = new JButton();
        returnBTN.setBounds(background.getWidth(null) - 150, background.getHeight(null) - 82, 120, 51);

        JButton[] buttons = {coinBTN, returnBTN};
        for (int i = 0; i < buttons.length; i++){
            buttons[i].setBorder(null);
            buttons[i].setFocusPainted(false);
            buttons[i].setContentAreaFilled(false);
            buttons[i].setBorderPainted(false);
            buttons[i].addActionListener(this);
            backgroundPanel.add(buttons[i]);
        }
        UIManager.put("Button.select", transparent);
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        new TutorialGUI(backgroundImage1).addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e){
                getBetAmount();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        if (button == coinBTN && !isButtonPressed){
            isButtonPressed = true;
            flipCoin();
        } else if (button == returnBTN){
            dispose();
            new CasinoGUI(player);
        }
    }
    
    private void getBetAmount(){
        String amount = "";
        String errorMessage;
        while (!isInteger(amount) || Integer.parseInt(amount) > player.getAmount() || Integer.parseInt(amount) < 0) {
            amount = (String)JOptionPane.showInputDialog(null, "enter the amount you would like to bet:", "how much would you bet...", JOptionPane.QUESTION_MESSAGE, coinIcon, null, null);
            if (amount == null){
                return;
            } else if (!isInteger(amount) || Integer.parseInt(amount) < 0) {
                errorMessage = "your input must be a postive integer!";
            } else if (Integer.parseInt(amount) > player.getAmount()){
                errorMessage = "you cannot bet more money than you have!";
            } else {
                break;
            }
            JOptionPane.showMessageDialog(null, errorMessage, "oops...", JOptionPane.ERROR_MESSAGE);
        }
        betAmount = Integer.parseInt(amount);
        player.updateMoney(-betAmount);
        betAmountLabel.setText(String.valueOf(betAmount));

        getHeadsOrTails();
    }

    private void getHeadsOrTails(){
        String[] options = {"Heads", "Tails"};

        String userChoice = (String) JOptionPane.showInputDialog(null, "would you like to bet on heads or tails?", "heads or tails?", JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        
        if (userChoice == null || userChoice.equals("Heads")){
            headsOrTails = 0;
            choiceLabel.setText("Heads");
        } else {
            headsOrTails = 1;
            choiceLabel.setText("Tails");
        }
        
    }

    private void flipCoin(){       
        coinFlip = (int)(Math.random() * 2);

        Timer timer = new Timer(500, new ActionListener() {
            int flipCount = 0; 
            @Override
            public void actionPerformed(ActionEvent e){
                if (flipCount >= 5){
                    Timer timer = (Timer) e.getSource();
                    timer.stop();

                    if (coinFlip == 0){
                        coinBTN.setEnabled(true);
                    }

                    getResult();
                }
                coinBTN.setEnabled(!coinBTN.isEnabled());
                flipCount++;
            }
        });
        timer.start();
    }

    private void getResult(){
        if (headsOrTails == coinFlip){
            player.updateMoney(betAmount * 2);
        }
        updatedTotalLabel.setText(String.valueOf(player.getAmount()));
        try {
            Thread.sleep(500);
        } catch (InterruptedException err) {
            System.err.println("Error: " + err);
        }

        if (headsOrTails == coinFlip){
            JOptionPane.showMessageDialog(null, "congratulations, you won! $" + betAmount*2 + " has been added to your account.", "congrats!", JOptionPane.DEFAULT_OPTION);
        } else {
            JOptionPane.showMessageDialog(null, "unfortunately, you lost. the money you bet has been removed from your account.", "nooo...", JOptionPane.DEFAULT_OPTION);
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