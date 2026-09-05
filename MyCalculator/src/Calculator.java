import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {
    int boardWidth = 360;
    int boardHeight = 540;

    //Color configuration
    Color customLightGray = new Color(212, 212, 210);
    Color customDarkGray = new Color(80, 80, 80);
    Color customOrange = new Color(255, 149, 0);
    Color customBlack = new Color(28, 28, 28);

    //Button Configuration
    String[] buttonValues = {
        "AC", "+/-", "%", "÷",
        "7", "8", "9", "x",
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "x", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};

    //A+B
    String A = "0";
    String operator = null;
    String B = null;

    //Window configuration 
    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();
    
    Calculator(){
        //frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.WHITE);
        displayLabel.setFont(new Font("Arial", Font.PLAIN,80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);
       
        buttonsPanel.setLayout(new GridLayout(5,4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel);

        for (int i = 0; i < buttonValues.length; i++){
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setText(buttonValue);
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));

            //Set button color for operators
            if (Arrays.asList(topSymbols).contains(buttonValue)){
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else if (Arrays.asList(rightSymbols).contains(buttonValue)){
                button.setBackground(customOrange);
                button.setForeground(Color.WHITE);
            }
            else {
                button.setBackground(customDarkGray);
                button.setForeground(Color.WHITE);
            }
            buttonsPanel.add(button);

            //Calculation Logic
            button.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();
                    
                    //Right Symbols
                    if (Arrays.asList(rightSymbols).contains(buttonValue)){
                        if (buttonValue == "=") {
                           if (A != null) {
                                A = checkSqrt(A);
                                B = checkSqrt(displayLabel.getText());

                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);

                                if (operator == "÷") {
                                    displayLabel.setText(removeZeroDecimal(numA/numB)); 
                                    clearAll();
                                }
                                else if (operator == "x") {
                                    displayLabel.setText(removeZeroDecimal(numA*numB));
                                    clearAll();
                                }
                                else if (operator == "-") {
                                    displayLabel.setText(removeZeroDecimal(numA-numB));
                                    clearAll();                           
                                }
                                else if (operator == "+") {
                                    displayLabel.setText(removeZeroDecimal(numA+numB));
                                    clearAll();
                                }
                            }
                        }
                       else if ("÷x-+".contains(buttonValue)) {
                            if (operator == null) {
                                A = displayLabel.getText();
                                displayLabel.setText("0");
                                B = "0";
                            }
                            operator = buttonValue;
                       }
                    }
                    //Top Symbols
                    else if (Arrays.asList(topSymbols).contains(buttonValue)){
                        if (buttonValue == "AC") {
                            clearAll();
                            displayLabel.setText("0");
                        }
                        else if (buttonValue == "+/-") {
                            double numDisplay = Double.parseDouble(displayLabel.getText());
                            numDisplay *= -1;
                            displayLabel.setText(removeZeroDecimal(numDisplay));
                        } 
                        else if (buttonValue == "%") {
                            double numDisplay = Double.parseDouble(displayLabel.getText());
                            numDisplay /= 100;
                            displayLabel.setText(removeZeroDecimal(numDisplay));
                        }
                    }
                    //Non-operators
                    else {
                        if (buttonValue == ".") {
                            if (!displayLabel.getText().contains(buttonValue))
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                        }
                        else if (buttonValue == "√") {   //----------------------------------------------- Optimize me? SQR Root
                            if (displayLabel.getText() == "0") {
                                displayLabel.setText(buttonValue);
                            }
                            else if (displayLabel.getText() != "0" && operator == null) {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                            else if (displayLabel.getText() != "0" && operator != null) {
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        }
                        else if ("0123456789".contains(buttonValue)){
                            if (displayLabel.getText() == "0") {
                                displayLabel.setText(buttonValue);
                            }
                            else {
/*                                 if (operator != null && A != null && B != null) {
                                    A = displayLabel.getText();
                                    displayLabel.setText(buttonValue);
                                    B = null;
                                }
                                else */
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                            }
                        }
                    }
                }
            });
        }
        frame.setVisible(true);

    }

    void clearAll() {
        A = "0";
        operator = null;
        B = null;      
    }

    String removeZeroDecimal(double numDisplay) {
        if (numDisplay % 1 == 0) {
            return Integer.toString((int) numDisplay);
        }
        return Double.toString(numDisplay); 
    }

    String checkSqrt(String num) {
        if (num.contains("√")) {
            String[] parts = num.split("√");
            double sqrtNum = Math.sqrt(Double.parseDouble(parts[1]));
            return Double.toString(sqrtNum);
        }
        return num;
    }
}
