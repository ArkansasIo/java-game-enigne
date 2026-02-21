package eldiron;

public class CodeEditor {
    public boolean showTemplate;
    public Object codeContent;
    public Object shaderContent;
    public String lastHeaderText;
    public String lastDataHeaderText;
    public VisibleCodePanel activePanel;

    public CodeEditor() {
        this.showTemplate = true;
        this.codeContent = null; // Stub for ContentContext
        this.shaderContent = null;
        this.lastHeaderText = "";
        this.lastDataHeaderText = "";
        this.activePanel = VisibleCodePanel.NONE;
    }

    // Add methods to match Rust CodeEditor struct
}

enum VisibleCodePanel {
    NONE,
    CODE,
    SHADE
}
