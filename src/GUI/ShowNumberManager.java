package GUI;

public class ShowNumberManager {
    public static void main(String[] args) {
        NumberManager manager = new NumberManager();
        new NumberManagerGUI(manager);
    }
}
