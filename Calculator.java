import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;;

public class Calculator {
    int boardWidth = 360;
    int boardHeight = 540;

    Color lightGray = new Color(212,212,210); // RGB values for custom colours
    Color darkGray = new Color(80,80,80);
    Color black = new Color(28,28,28);
    Color blue = new Color(129,219,255);

    String[] buttonValues = {
        "AC", "+/-", "%", "÷", 
        "7", "8", "9", "×", 
        "4", "5", "6", "-",
        "1", "2", "3", "+",
        "0", ".", "√", "="
    };
    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"AC", "+/-", "%"};


    JFrame frame = new JFrame("Calculator"); //pass title into constructor
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    // keeps track of the two numbers and the operator 
    String A = "0"; // first # always starts as zero until changed 
    String operator = null;
    String B = null;
    

    Calculator() {
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(black);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0"); // default text
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5,4));
        buttonsPanel.setBackground(black);
        frame.add(buttonsPanel);

        for(int i = 0; i < buttonValues.length; i++) {
            JButton button = new JButton();
            String buttonValue = buttonValues[i];
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setText(buttonValue);
            button.setFocusable(false);
            button.setBorder(new LineBorder(black));
            if(Arrays.asList(topSymbols). contains(buttonValue)) {
                button.setBackground(lightGray);
                button.setForeground(black);
            }
            else if(Arrays.asList(rightSymbols). contains(buttonValue)) {
                button.setBackground(blue);
                button.setForeground(Color.white); //makes textcolor white
            }
            else {
                button.setBackground(darkGray);
                button.setForeground(Color.white);
            }
            buttonsPanel.add(button);

            button.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton)e.getSource(); // Event e is a click and the source of the click is a JButton
                    String buttonValue = button.getText();
                    if(Arrays.asList(rightSymbols).contains(buttonValue)) {
                        if(buttonValue == "=") {
                            if (A != null) {
                                B = displayLabel.getText(); // saves # to B
                                double numA = Double.parseDouble(A);
                                double numB = Double.parseDouble(B);
                                double result = 0; 

                                switch (operator) {
                                    case "+":
                                        result = numA + numB;
                                        displayLabel.setText(removeZeroDecimal(result));
                                        break;
                                    case "-":
                                        result = numA - numB;
                                        displayLabel.setText(removeZeroDecimal(result));
                                        break;
                                    case "×":
                                        result = numA * numB;
                                        displayLabel.setText(removeZeroDecimal(result));
                                        break;
                                    case "÷":
                                        if(numA != 0) {
                                            result = numA / numB;
                                            displayLabel.setText(removeZeroDecimal(result));
                                        }
                                            
                                        else {
                                            displayLabel.setText("ERROR");
                                            return;
                                        }    
                                        break;
                                    default:
                                        displayLabel.setText("ERROR");
                                        return;
                                    

                                }
                                clearAll();
                            }

                        }
                        else if("+-×÷".contains(buttonValue)) {
                            if(operator == null) { // if operator has not yet been selected 
                                A = displayLabel.getText(); // save the first # (A)
                                displayLabel.setText("0"); // reset the text to zero 
                                B = "0";
                            }
                            operator = buttonValue; // if operator has alreayd been selected just change it 
                        }
                        

                    }

                    else if(Arrays.asList(topSymbols).contains(buttonValue)) {
                        if(buttonValue == "AC") {
                            clearAll();
                            displayLabel.setText("0");
                        }
                        else if(buttonValue == "+/-") {
                            double numDisplay = Double.parseDouble(displayLabel.getText()); // convert strinf to double 
                            numDisplay *= -1;
                            displayLabel.setText(removeZeroDecimal(numDisplay));
                            //DoubletoSting method gives an unecessary decimal point 

                        }
                        else if(buttonValue == "%") {
                            double numDisplay = Double.parseDouble(displayLabel.getText()); 
                            numDisplay /= 100;
                            displayLabel.setText(removeZeroDecimal(numDisplay));

                        }
                    }

                    else {
                        if(buttonValue == ".") {
                            if(!displayLabel.getText().contains(buttonValue))
                                displayLabel.setText(displayLabel.getText() + buttonValue);

                        }
                        else if(buttonValue == "√") {
                            double numDisplay = Double.parseDouble(displayLabel.getText()); 
                            numDisplay = Math.sqrt(numDisplay);
                            displayLabel.setText(removeZeroDecimal(numDisplay));

                        }
                        else if(("0123456789").contains(buttonValue)) {
                            if(displayLabel.getText() == "0") 
                                displayLabel.setText(buttonValue);
                            else
                                displayLabel.setText(displayLabel.getText() + buttonValue);
                        }


                    }
                }
                
            });
        }
    }

    String removeZeroDecimal(double numDisplay) {
        if(numDisplay %1 == 0)
            return Integer.toString((int)numDisplay);
        else
            return Double.toString(numDisplay);
    }
    void clearAll() {
    A = "0"; 
    operator = null;
    B = null;
    }


    
}
