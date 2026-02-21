package eldiron;

public class TilemapEditor {
    public Object currTilemapId;
    public AddMode addMode;

    public TilemapEditor() {
        this.currTilemapId = null; // Stub for Uuid
        this.addMode = AddMode.SINGLE;
    }
}

enum AddMode {
    SINGLE,
    ANIM,
    MULTI
}
