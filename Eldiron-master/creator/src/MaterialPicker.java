package eldiron;

import java.util.HashMap;
import java.util.Map;

public class MaterialPicker {
    public String id;
    public Map<String, Object> tileIds;
    public Map<String, String> tileText;
    public String filter;
    public byte filterRole;
    public float zoom;
    public Object currMaterial;

    public MaterialPicker(String id) {
        this.id = id;
        this.tileIds = new HashMap<>();
        this.tileText = new HashMap<>();
        this.filter = "";
        this.filterRole = 0;
        this.zoom = 1.5f;
        this.currMaterial = null;
    }
}
