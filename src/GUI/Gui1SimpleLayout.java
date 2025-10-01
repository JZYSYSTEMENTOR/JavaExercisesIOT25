package GUI;
// Lägg till en till knapp som du lägger till en ActionListener till, 
// när man klickar på knappen så ska texten ändras på knappen.

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Gui1SimpleLayout implements ActionListener{

  private JFrame frame;
  private JButton button;
  private JButton button2;

  private JTextField textField;

  
  public Gui1SimpleLayout() {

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

  // BorderLayout - proportionell skalning
  // Mittområdet expanderar automatiskt för att fylla det återstående utrymmet, 
  // och expanderar och krymper med fönstret.

  // De andra områdena (NORD/SYD/ÖST/VÄST) har en fast höjd 
  // eller bredd men expanderar horisontellt eller vertikalt.
  // private void createGUI() {

  //     frame.setLayout(new BorderLayout());

  //     // adding components to different positions
  //     frame.add(button, BorderLayout.NORTH);    // upp
  //     frame.add(button2, BorderLayout.SOUTH);   // down
  //     frame.add(textField, BorderLayout.CENTER); // middle

  //     frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  //     frame.setSize(800, 500);
  //     frame.setLocationRelativeTo(null);

  //     button.addActionListener(this);
  //     button2.addActionListener(this);

  //     frame.setVisible(true);
  // }

  // GridLayout - jämnt fördelat efter rader och kolumner, skala proportionellt
  // När förstrets storlek ändras delas varje rutnät automatiskt lika
  // Används där jämnt fördelat proportionellt krävs
  // private void createGUI() {

  //     frame.setLayout(new GridLayout(2, 1));

  //     JPanel buttonPanel = new JPanel();
  //     buttonPanel.add(button);
  //     buttonPanel.add(button2);

  //     frame.add(buttonPanel); 
  //     frame.add(textField);

  //     frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
  //     frame.setSize(800, 500);
  //     frame.setLocationRelativeTo(null);

  //     button.addActionListener(this);
  //     button2.addActionListener(this);

  //     frame.setVisible(true);
  // }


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

