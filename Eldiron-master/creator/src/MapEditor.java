package eldiron;

public class MapEditor {
    public Object currTileUuid;
    public int[] iconNormalBorderColor;
    public int[] iconSelectedBorderColor;

    public MapEditor() {
        this.currTileUuid = null; // Stub for Uuid
        this.iconNormalBorderColor = new int[] {100, 100, 100, 255};
        this.iconSelectedBorderColor = new int[] {255, 255, 255, 255};
    }

    // Add methods to match Rust MapEditor struct
}
