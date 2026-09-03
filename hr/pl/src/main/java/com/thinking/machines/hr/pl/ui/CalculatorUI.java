package com.thinking.machines.hr.pl.ui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class CalculatorUI extends JDialog {
    private JTextField valueTextField;
    private JTextField resultTextField;
    private JLabel valueLabel;
    private JLabel resultLabel;
    private JButton calcButton;

    public CalculatorUI(JFrame parentFrame) {
        super(parentFrame, "Calculator", true);
        initComponent();
        setAppearence();
        addListeners();
    }

    public void initComponent() {
        valueLabel = new JLabel("Value (Expression)");
        valueTextField = new JTextField();
        valueTextField.setFont(new Font("Verdana", Font.BOLD, 18));
        
        resultLabel = new JLabel("Result");
        resultTextField = new JTextField();
        resultTextField.setFont(new Font("Verdana", Font.BOLD, 22));
        resultTextField.setForeground(new Color(0, 102, 0)); // Dark Green
        resultTextField.setEditable(false);
        resultTextField.setBackground(new Color(235, 235, 235));

        calcButton = new JButton("Calculate");
        calcButton.setFont(new Font("Verdana", Font.BOLD, 14));
        calcButton.setBackground(new Color(30, 80, 150));
        calcButton.setForeground(Color.WHITE);
    }

    public void setAppearence() {
        try {
            Image icon = Toolkit.getDefaultToolkit().getImage(getClass().getResource("/icons/calculator.png"));
            setIconImage(icon);
        } catch (Exception e) {}

        setLayout(null);
        getContentPane().setBackground(new Color(230, 240, 250));

        // Positioning
        valueLabel.setBounds(20, 20, 200, 20);
        valueTextField.setBounds(20, 45, 645, 45);

        resultLabel.setBounds(20, 110, 200, 20);
        resultTextField.setBounds(20, 135, 450, 45);
        calcButton.setBounds(485, 135, 180, 45);

        // ==========================================
        // YAHI WO LINES HAIN JO PICHLE CODE MEIN CHHUT GAYI THI!
        // ==========================================
        add(valueLabel);
        add(valueTextField);
        add(resultLabel);
        add(resultTextField);
        add(calcButton);
        // ==========================================

        int width = 700;
        int height = 250;
        setSize(width, height);
        setResizable(false);
        
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        setLocation((d.width - width) / 2, 200); 
    }

    public void addListeners() {
        valueTextField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                performCalculation();
            }
        });

        calcButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ev) {
                performCalculation();
            }
        });
    }

    private void performCalculation() {
        String exp = valueTextField.getText().trim();
        if(exp.isEmpty()) return;
        try {
            double res = eval(exp);
            if(res == (long) res) resultTextField.setText(String.format("%d", (long) res));
            else resultTextField.setText(String.format("%.2f", res));
        } catch (Exception e) {
            resultTextField.setText("Error");
        }
    }

    public static double eval(final String str) {
        return new Object() {
            int pos = -1, ch;
            void nextChar() { ch = (++pos < str.length()) ? str.charAt(pos) : -1; }
            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) { nextChar(); return true; }
                return false;
            }
            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < str.length()) throw new RuntimeException("Unexpected: " + (char)ch);
                return x;
            }
            double parseExpression() {
                double x = parseTerm();
                for (;;) {
                    if      (eat('+')) x += parseTerm();
                    else if (eat('-')) x -= parseTerm();
                    else return x;
                }
            }
            double parseTerm() {
                double x = parseFactor();
                for (;;) {
                    if      (eat('*')) x *= parseFactor();
                    else if (eat('/')) x /= parseFactor();
                    else return x;
                }
            }
            double parseFactor() {
                if (eat('+')) return parseFactor();
                if (eat('-')) return -parseFactor();
                double x;
                int startPos = this.pos;
                if ((ch >= '0' && ch <= '9') || ch == '.') {
                    while ((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                    x = Double.parseDouble(str.substring(startPos, this.pos));
                } else {
                    throw new RuntimeException("Unexpected: " + (char)ch);
                }
                return x;
            }
        }.parse();
    }
}