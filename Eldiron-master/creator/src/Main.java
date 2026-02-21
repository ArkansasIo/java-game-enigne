package eldiron;

public class Main {
    public static void main(String[] args) {
        // Simulate setting backtrace env (not needed in Java)
        // Simulate locale selection (stub)
        Editor editor = new Editor();
        TheApp app = new TheApp();
        app.setCmdLineArgs(args);
        app.run(editor);
    }
}
