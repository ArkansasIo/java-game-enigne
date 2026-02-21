package eldiron;

public class RenderEditor {
    public int[] dragCoord;
    public boolean edited;
    public Object accumBuffer;

    public RenderEditor() {
        this.dragCoord = new int[] {0, 0};
        this.edited = false;
        this.accumBuffer = null; // Stub for AccumBuffer
    }
}

enum RenderMoveAction {
    FORWARD,
    BACKWARD,
    LEFT,
    RIGHT
}
