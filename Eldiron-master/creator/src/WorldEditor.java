package eldiron;

public class WorldEditor {
    public Object orbitCamera;
    public Object terrainHit;
    public int[] dragCoord;
    public BrushType brushType;

    public WorldEditor() {
        this.orbitCamera = null; // Stub for D3OrbitCamera
        this.terrainHit = null;
        this.dragCoord = new int[] {0, 0};
        this.brushType = BrushType.ELEVATION;
    }
}

enum BrushType {
    ELEVATION,
    FILL,
    SMOOTH,
    FRACTAL,
    FIXED
}
