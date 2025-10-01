package GUI;

import javax.swing.*;
import java.awt.event.*;

public class ButtonExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Knapp-exempel");
        JButton button = new JButton("Klicka här");

        // Lägg till en händelselyssnare på knappen
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(frame, "Du klickade på knappen!");
            }
        });

        //lägg till knappen för den ska synas inuti fönstret
        frame.add(button);
        frame.setSize(200, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

