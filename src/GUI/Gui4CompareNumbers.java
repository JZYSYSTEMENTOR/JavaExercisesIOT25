package GUI;
// Byt namn på de två knapparna du skapat, skriv in två nya valfria nummer.
// När du klickar på en av knapparna nu så ska det i textrutan dyka upp 
// vilket av dessa två nummer som är högst.
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Gui4CompareNumbers implements ActionListener {

    private JFrame frame;
    private JButton button1;
    private JButton button2;
    private JTextField textField;

    // spara numren som knapparna representerar
    private int number1 = 7;
    private int number2 = 12;

    public Gui4CompareNumbers() {
        frame = new JFrame("Compare Numbers");

        // sätt knapptexten till numren
        button1 = new JButton(String.valueOf(number1));
        button2 = new JButton(String.valueOf(number2));

        textField = new JTextField(15);

        createGUI();
    }

    private void createGUI() {
        JPanel panel = new JPanel(new FlowLayout());

        panel.add(button1);
        panel.add(button2);
        panel.add(textField);

        frame.add(panel);
        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        button1.addActionListener(this);
        button2.addActionListener(this);

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // jämför talen och skriv ut det största i textfältet
        int max = Math.max(number1, number2);
        textField.setText("Störst är: " + max);
    }

    public static void main(String[] args) {
        new Gui4CompareNumbers();
    }
}
