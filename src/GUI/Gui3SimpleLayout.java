package GUI;

// Använd föregående kod och lägg till ytterligare en knapp, 
// när man klickar på den första knappen ska texten ändras på den nya knappen.
// Bonusuppgift, se om du kan googla och hitta hur man ändrar bakgrundsfärg, 
// när man klickar på ex knapp nummer ett så byter textfältet bakgrundsfärg.

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gui3SimpleLayout implements ActionListener{

  // private static final String BUTTON1_DEFAULT = "Show text beside";
  // private static final String BUTTON2_DEFAULT = "Reset Button";

  private JFrame frame;
  private JButton button;
  private JButton button2;
  // tredje knappen
  private JButton button3;

  private JTextField textField;
  private JPanel panel;
  
  public Gui3SimpleLayout() {

    frame = new JFrame("Button");
    button = new JButton("Show text beside");
    button2 = new JButton("Reset");
    button3 = new JButton("Hello");
      
    textField = new JTextField(10);
    createGUI();
  }

  private void createGUI() {
    // use the instance variable 
    panel = new JPanel();
    // set default color - setBackground()
    panel.setBackground(null);
    panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

    panel.add(button);
    button.setBackground(null);
    panel.add(button2);
    panel.add(button3);
    // Lägg till textField
    panel.add(textField);

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.add(panel, BorderLayout.CENTER);
    frame.setSize(800, 500);
    frame.setLocationRelativeTo(null);

    button.addActionListener(this);
    // lägg till actionListener för button2
    button2.addActionListener(this);
    // lägg till actionListener för button3
    button3.addActionListener(this);
    // lägg till actionListener för textField
    frame.setVisible(true);

  }


  @Override
  public void actionPerformed(ActionEvent e) {

    Object source = e.getSource();

    if (source == button) {
      button.setText("Clicked!");
      textField.setText("Hello World");
      button3.setText("Text in the button is changed");
    }
    if (source == button2) {
      button2.setText("reset button");
      textField.setText("");
      button.setText("Show text beside");
      button3.setText("Hello");
      // reset background color
      panel.setBackground(null);
    }
    if (source == button3) {
        // change panel background color
        panel.setBackground(java.awt.Color.green);
        // more colors: https://docs.oracle.com/javase/8/docs/api/java/awt/Color.html
        // frame.getContentPane().setBackground(java.awt.Color.CYAN);
        // // or if you only want the inner panel:
        // ((JPanel) frame.getContentPane().getComponent(0)).setBackground(java.awt.Color.PINK);
    }

    
  }
  // @Override
  // public void actionPerformed(ActionEvent e) {
  //     Object source = e.getSource();

  //     if (source == button) {
  //         button.setText("Clicked!");
  //         textField.setText("Hello World");
  //     } else if (source == button2) {
  //         resetUI();
  //     }
  // }

  // // 👇 dedicated reset method
  // private void resetUI() {
  //     button.setText(BUTTON1_DEFAULT);
  //     button2.setText(BUTTON2_DEFAULT);
  //     textField.setText("");
  // }
}

