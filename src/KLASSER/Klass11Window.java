package KLASSER;

public class Klass11Window {
    private boolean windowClosed;

    public Klass11Window(boolean windowClosed) {
        this.windowClosed = windowClosed;
    }

    public String closeWindow() {
        return "the window is" + (windowClosed ? " closed" : " opened");
    }

    public boolean isWindowClosed() {
        return windowClosed;
    }

    public void setWindowClosed(boolean windowClosed) {
        this.windowClosed = windowClosed;
    }
}
