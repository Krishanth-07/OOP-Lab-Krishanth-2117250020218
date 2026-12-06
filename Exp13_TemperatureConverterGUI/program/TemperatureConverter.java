package javaFX;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TemperatureConverter extends JFrame {

    private JTextField inputField;
    private JLabel resultLabel;
    private JButton cToFButton;
    private JButton fToCButton;
    private JButton clearButton;

    public TemperatureConverter() {
        setTitle("Krishanth R 2117250020218");
        setSize(420, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4, 1, 10, 10));

        // Header: name and register number
        JPanel headerPanel = new JPanel(new GridLayout(2, 1));
        
        
        add(headerPanel);

        // Input row
        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Enter Temperature:"));
        inputField = new JTextField(15);
        inputPanel.add(inputField);
        add(inputPanel);

        // Buttons row
        JPanel buttonPanel = new JPanel(new FlowLayout());
        cToFButton = new JButton("C to F");
        fToCButton = new JButton("F to C");
        clearButton = new JButton("Clear");
        buttonPanel.add(cToFButton);
        buttonPanel.add(fToCButton);
        buttonPanel.add(clearButton);
        add(buttonPanel);

        // Result row
        resultLabel = new JLabel("", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(resultLabel);

        // Button actions
        cToFButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convertTemperature(true);
            }
        });

        fToCButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                convertTemperature(false);
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                inputField.setText("");
                resultLabel.setText("");
            }
        });
    }

    private void convertTemperature(boolean celsiusToFahrenheit) {
        String text = inputField.getText().trim();

        if (text.isEmpty()) {
            resultLabel.setText("Please enter a temperature value.");
            return;
        }

        try {
            double input = Double.parseDouble(text);
            if (celsiusToFahrenheit) {
                double fahrenheit = (input * 9.0 / 5.0) + 32.0;
                resultLabel.setText(String.format("Result: %.2f °F", fahrenheit));
            } else {
                double celsius = (input - 32.0) * 5.0 / 9.0;
                resultLabel.setText(String.format("Result: %.2f °C", celsius));
            }
        } catch (NumberFormatException ex) {
            resultLabel.setText("Invalid input! Please enter a numeric value.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new TemperatureConverter().setVisible(true);
            }
        });
    }
}