package GUI;

import javax.swing.*;

public class HelloSwing {
    public static void main(String[] args) {
        // 1. Skapa ett fönster
        JFrame frame = new JFrame("Mitt första Swing-program");

        // 2. Skapa en textetikett
        JLabel label = new JLabel("Hej, Swing!", JLabel.CENTER);

        // 3. Lägg till etiketten i fönstret
        frame.add(label);

        // 4. Ställ in storlek på fönstret
        frame.setSize(300, 200);

        // 5. Bestäm vad som händer när man stänger fönstret
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 6. Visa fönstret
        frame.setVisible(true);
    }
}

