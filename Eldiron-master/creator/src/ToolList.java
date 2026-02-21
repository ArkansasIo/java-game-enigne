package eldiron;

import java.util.ArrayList;
import java.util.List;

public class ToolList {
    public Object serverTime;
    public String renderButtonText;
    public List<Tool> gameTools;
    public int currGameTool;
    public List<EditorTool> editorTools;
    public int currEditorTool;
    public boolean editorMode;

    public ToolList() {
        this.serverTime = null; // Stub for TheTime
        this.renderButtonText = "";
        this.gameTools = new ArrayList<>();
        this.currGameTool = 0;
        this.editorTools = new ArrayList<>();
        this.currEditorTool = 0;
        this.editorMode = false;
    }
}

interface Tool {}
interface EditorTool {}
