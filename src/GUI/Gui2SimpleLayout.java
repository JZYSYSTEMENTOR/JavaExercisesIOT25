package GUI;

// Lägg till ett textfält bredvid din knapp (tips, JTextField), 
// när man klickar på knappen du skapade i övning 1 så ska textfältet uppdateras med texten “Hello World!”.

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.AbstractAction;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gui2SimpleLayout implements ActionListener{

  // private static final String BUTTON1_DEFAULT = "Show text beside";
  // private static final String BUTTON2_DEFAULT = "Reset Button";

  private JFrame frame;
  private JButton button;
  private JButton button2;

  private JTextField textField;

  
  public Gui2SimpleLayout() {

    frame = new JFrame("Button");
    button = new JButton("Show text beside");
    button2 = new JButton("Reset");
    // 2. setColumns, but the height is still controlled by the layout manager or setPreferredSize
    textField = new JTextField(10);
    createGUI();
  }

  private void createGUI() {
  
    JPanel panel = new JPanel();
    panel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));

    panel.add(button);
    panel.add(button2);

    // Lägg till textField
    panel.add(textField);

    // Several methods for adjusting the components' size
    // 1. setPreferredSize
    // button.setPreferredSize(new Dimension(100, 50)); // width 100px, height 50px
    // button2.setPreferredSize(new Dimension(50, 100)); 
    // textField.setPreferredSize(new Dimension(200, 100));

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
      textField.setText("Hello World");
    }
    if (source == button2) {
      button2.setText("reset button");
      textField.setText("");
      button.setText("Show text beside");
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

