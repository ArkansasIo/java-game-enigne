package eldiron;

import java.util.HashMap;
import java.util.Map;

public class DockManager {
    public DockManagerState state;
    public Map<String, Dock> docks;
    public Map<String, Integer> editorCanvases;
    public Map<String, Dock> editorDocks;
    public String dock;
    public int index;
    public Integer editorIndex;
    public boolean supportsUndo;

    public DockManager() {
        this.state = DockManagerState.MINIMIZED;
        this.docks = new HashMap<>();
        this.editorCanvases = new HashMap<>();
        this.editorDocks = new HashMap<>();
        this.dock = "Tiles";
        this.index = 0;
        this.editorIndex = null;
        this.supportsUndo = false;
        // Add stub docks
        docks.put("Tiles", new TilesDock());
        docks.put("Visual Code", new VisualCodeDock());
    }
}

enum DockManagerState {
    MINIMIZED,
    MAXIMIZED,
    EDITOR
}

interface Dock {}
class TilesDock implements Dock {}
class VisualCodeDock implements Dock {}
// ...add other dock classes as needed
