package GUI;

// A class with a more simple layout so you can add more
// components.

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleLayout implements ActionListener{


  private JFrame frame;
  private JButton button;
  private JButton button2;

  private JTextField textField;

  
  public SimpleLayout() {

    frame = new JFrame("Button");
    button = new JButton("Button");
    button2 = new JButton("Button2");
      
    textField = new JTextField("It is empty!");
    createGUI();
  }

  private void createGUI() {
  
    JPanel panel = new JPanel();
    panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

    panel.add(button);
    panel.add(button2);
    // Lägg till textField
    panel.add(textField);

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.add(panel, BorderLayout.CENTER);
    frame.setSize(800, 500);
    frame.setLocationRelativeTo(null);

    button.addActionListener(this);
    // lägg till actionListener för button2
    button2.addActionListener(this);
    // lägg till actionListener för textField
    frame.setVisible(true);

  }


  @Override
  public void actionPerformed(ActionEvent e) {

    Object source = e.getSource();

    if (source == button) {
      button.setText("Clicked!");
      textField.setText("It is changed");;
    }
    if (source == button2) {
      button2.setText("reset button");
      button.setText("button");
    }
    
  }

}

