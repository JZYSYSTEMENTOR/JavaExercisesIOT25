package GUI;

import javax.swing.*;
import java.awt.*;

// Class for the GUI (handles layout and user interaction)
class NumberManagerGUI extends JFrame {

    NumberManager manager;
    DefaultListModel<Integer> listModel;
    JList<Integer> numberList;
    JTextField inputField;

    public NumberManagerGUI(NumberManager manager) {
        this.manager = manager;

        setTitle("Number Manager");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // List setup (center of window)
        listModel = new DefaultListModel<>();
        numberList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(numberList);
        add(scrollPane, BorderLayout.CENTER);

        // Input + buttons (bottom)
        JPanel bottomPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.BOTH;

        inputField = new JTextField();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.5;
        bottomPanel.add(inputField, gbc);

        JButton addButton = new JButton("Add Number");
        addButton.addActionListener(e -> addNumber());
        gbc.gridx = 1;
        gbc.weightx = 0.25;
        bottomPanel.add(addButton, gbc);

        JButton removeButton = new JButton("Remove Selected");
        removeButton.addActionListener(e -> removeSelected());
        gbc.gridx = 2;
        gbc.weightx = 0.25;
        bottomPanel.add(removeButton, gbc);

        add(bottomPanel, BorderLayout.SOUTH);

        setSize(500, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addNumber() {
        try {
            int number = Integer.parseInt(inputField.getText());
            manager.addNumber(number);
            listModel.addElement(number);
            inputField.setText("");
        } 
        catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid integer.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removeSelected() {
        int index = numberList.getSelectedIndex();
        if (index != -1) {
            manager.removeNumber(index);
            listModel.remove(index);
        } 
        else {
            JOptionPane.showMessageDialog(this, "Please select a number to remove.", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }
}