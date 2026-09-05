import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CalculatorRegressionTest {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        JButton[] buttons = findButtons(calc);
        click(buttons, "5");
        click(buttons, "+");
        click(buttons, "2");
        click(buttons, "=");
        click(buttons, "1");

        String result = calc.displayLabel.getText();
        System.out.println("display=" + result);
        if (!"1".equals(result)) {
            throw new AssertionError("Expected next input after '=' to start fresh, but got: " + result);
        }
    }

    private static JButton[] findButtons(Calculator calc) {
        Container root = calc.frame.getContentPane();
        java.util.List<JButton> found = new java.util.ArrayList<>();
        findButtons(root, found);
        return found.toArray(new JButton[0]);
    }

    private static void findButtons(Container container, List<JButton> found) {
        for (java.awt.Component c : container.getComponents()) {
            if (c instanceof JButton) {
                found.add((JButton) c);
            } else if (c instanceof Container) {
                findButtons((Container) c, found);
            }
        }
    }

    private static void click(JButton[] buttons, String text) {
        for (JButton button : buttons) {
            if (text.equals(button.getText())) {
                button.doClick();
                return;
            }
        }
        throw new IllegalArgumentException("Button not found: " + text);
    }
}
