package GUI;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Gui5Panel implements ActionListener {

    private JFrame frame;
    private JButton button1;
    private JButton button2;
    private JTextField textField;

    // Numbers represented by the buttons
    private int number1 = 7;
    private int number2 = 12;

    public Gui5Panel() {
        frame = new JFrame("Compare Numbers");

        button1 = new JButton(String.valueOf(number1));
        button2 = new JButton(String.valueOf(number2));

        textField = new JTextField(15);

        createGUI();
    }

    private void createGUI() {
        frame.setLayout(new BorderLayout()); // Use BorderLayout for frame

        // Panel for buttons
        // FlowLayout moves the components inside a panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(Color.CYAN);
        buttonPanel.add(button1);
        buttonPanel.add(button2);

        // Panel for text field
        JPanel textPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        textPanel.setBackground(Color.LIGHT_GRAY);
        textPanel.add(textField);

        // Add panels to the frame
        // BorderLayout moves the panel
        frame.add(buttonPanel, BorderLayout.SOUTH);
        frame.add(textPanel, BorderLayout.CENTER);

        frame.setSize(300, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        button1.addActionListener(this);
        button2.addActionListener(this);

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int max = Math.max(number1, number2);
        textField.setText("Störst är: " + max);
    }
}

