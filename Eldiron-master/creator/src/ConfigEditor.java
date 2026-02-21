package eldiron;

public class ConfigEditor {
    public int targetFps;
    public int gameTickMs;
    public int[] viewport;
    public int gridSize;

    public ConfigEditor() {
        this.targetFps = 30;
        this.gameTickMs = 250;
        this.viewport = new int[] {800, 600};
        this.gridSize = 32;
    }

    // Add methods to match Rust ConfigEditor struct
}