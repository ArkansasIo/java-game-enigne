package eldiron;

import java.util.HashMap;
import java.util.Map;

public class NodeEditor {
    public NodeContext context;
    public Object graph;
    public Map<String, String> categories;

    public NodeEditor() {
        this.context = NodeContext.REGION;
        this.graph = null; // Stub for ShapeFXGraph
        this.categories = new HashMap<>();
        categories.put("ShapeFX", "#c49a00");
        categories.put("Render", "#e53935");
        categories.put("Modifier", "#00bfa5");
        categories.put("FX", "#7e57c2");
        categories.put("Shape", "#4285F4");
    }
}

enum NodeContext {
    REGION,
    SHAPE,
    MATERIAL,
    GLOBAL_RENDER,
    SCREEN
}
