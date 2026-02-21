package eldiron;

import java.util.HashMap;
import java.util.Map;

public class TilePicker {
    public String id;
    public Map<String, Object> tileIds;
    public String filter;
    public byte filterRole;
    public float zoom;
    public Object currTile;

    public TilePicker(String id) {
        this.id = id;
        this.tileIds = new HashMap<>();
        this.filter = "";
        this.filterRole = 0;
        this.zoom = 1.5f;
        this.currTile = null;
    }
}
