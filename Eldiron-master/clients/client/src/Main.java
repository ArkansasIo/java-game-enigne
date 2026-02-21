// Java equivalent of main.rs
package eldiron;

public class Main {
    public static void main(String[] args) {
        Client client = new Client();
        client.setCmdLineArgsEarly(args);
        TheApp app = new TheApp();
        app.run(client);
    }
}