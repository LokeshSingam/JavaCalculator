package com.example;

import javax.swing.*;
import java.awt.*;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

public class CalculatorApp {

    private JTextField display;
    private StringBuilder currentExpression = new StringBuilder();
    private ScriptEngine engine;

    public CalculatorApp() {
        buildUI();
    }

    private void buildUI() {
        engine = new ScriptEngineManager().getEngineByName("JavaScript");

        JFrame frame = new JFrame("Swing Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        display = new JTextField();
        display.setEditable(false);
        display.setPreferredSize(new Dimension(240, 50));

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);

        // display spans 4 columns at row 0
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 4;
        gbc.weightx = 1.0;
        panel.add(display, gbc);

        String[][] buttons = {
            {"7", "8", "9", "/"},
            {"4", "5", "6", "*"},
            {"1", "2", "3", "-"},
            {"0", ".", "=", "+"},
            {"C"}
        };

        for (int row = 0; row < buttons.length; row++) {
            for (int col = 0; col < buttons[row].length; col++) {
                String text = buttons[row][col];
                JButton button = new JButton(text);
                button.setPreferredSize(new Dimension(60, 60));
                button.addActionListener(e -> handleButton(text));

                gbc.gridx = col;
                gbc.gridy = row + 1; // +1 because row 0 is display
                gbc.gridwidth = 1;
                gbc.weightx = 0.0;
                panel.add(button, gbc);
            }
        }

        frame.setContentPane(panel);
        frame.pack();
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void handleButton(String text) {
        switch (text) {
            case "C":
                currentExpression.setLength(0);
                display.setText("");
                break;
            case "=":
                try {
                    Object result = engine.eval(currentExpression.toString());
                    display.setText(result == null ? "" : result.toString());
                    currentExpression.setLength(0);
                } catch (ScriptException e) {
                    display.setText("Error");
                    currentExpression.setLength(0);
                }
                break;
            default:
                currentExpression.append(text);
                display.setText(currentExpression.toString());
                break;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorApp());
    }
}
