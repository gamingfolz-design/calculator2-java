import javax.swing.*;
import java.awt.*;

public class calculator2 extends JFrame {

    private JTextField display;
    private double firstNumber = 0;
    private char operation = ' ';
    private boolean startNewNumber = true;

    public calculator2() {
        setTitle("Calculator2");
        setSize(260, 360);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        // Дисплей
        display = new JTextField("0");
        display.setFont(new Font("Segoe UI", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(display, BorderLayout.NORTH);

        // Панель кнопок
        JPanel panel = new JPanel(new GridLayout(5, 4, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
            "7", "8", "9", "+",
            "4", "5", "6", "-",
            "1", "2", "3", "=",
            "0", "C", "", ""
        };

        for (String text : buttons) {
            if (text.equals("")) {
                panel.add(new JLabel());
            } else {
                panel.add(createButton(text));
            }
        }

        add(panel, BorderLayout.CENTER);
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Segoe UI", Font.BOLD, 16));
        button.setFocusPainted(false);

        button.addActionListener(e -> handleInput(text));
        return button;
    }

    private void handleInput(String text) {
        if (text.matches("\\d")) {
            if (startNewNumber) {
                display.setText(text);
                startNewNumber = false;
            } else {
                display.setText(display.getText() + text);
            }
        }
        else if (text.equals("+") || text.equals("-")) {
            firstNumber = Double.parseDouble(display.getText());
            operation = text.charAt(0);
            startNewNumber = true;
        }
        else if (text.equals("=")) {
            double secondNumber = Double.parseDouble(display.getText());
            double result = 0;

            if (operation == '+') {
                result = firstNumber + secondNumber;
            } else if (operation == '-') {
                result = firstNumber - secondNumber;
            }

            display.setText(String.valueOf(result));
            startNewNumber = true;
            operation = ' ';
        }
        else if (text.equals("C")) {
            display.setText("0");
            firstNumber = 0;
            operation = ' ';
            startNewNumber = true;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new calculator2().setVisible(true);
        });
    }
}
